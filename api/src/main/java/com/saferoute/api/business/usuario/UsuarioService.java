package com.saferoute.api.business.usuario;

import com.saferoute.api.business.perfil.PerfilRepository;
import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.config.security.TokenService;
import com.saferoute.api.dto.LoginRequestDTO;
import com.saferoute.api.dto.LoginResponseDTO;
import com.saferoute.api.dto.UsuarioCadastroDTO;
import com.saferoute.api.dto.UsuarioDTO;
import com.saferoute.api.enums.TipoPerfilEnum;
import com.saferoute.api.exception.NaoAutorizadoException;
import com.saferoute.api.exception.RecursoNaoEncontradoException;
import com.saferoute.api.exception.RegraNegocioException;
import com.saferoute.api.model.Perfil;
import com.saferoute.api.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PerfilRepository perfilRepository;

    @Autowired
    private UsuarioEntityConverter usuarioEntityConverter;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private SecurityUtil securityUtil;

    @Transactional
    public UsuarioDTO cadastrarUsuario(UsuarioCadastroDTO dto) {
        if (dto.getPerfilDesejado() != null && !dto.getPerfilDesejado().isBlank()) {
            String perfil = dto.getPerfilDesejado().toUpperCase().trim();
            if (perfil.contains("RESG") || perfil.contains("ADMN") || perfil.contains("RESGATE")) {
                throw new RegraNegocioException("Perfis de Equipe de Resgate e Administrador não podem ser criados pelo cadastro público.");
            }
        }

        if (usuarioRepository.existsByEmailLoginAndFlExclusaoFalse(dto.getEmailLogin())) {
            throw new RegraNegocioException("Já existe uma conta cadastrada com este e-mail.");
        }

        Perfil perfilTrilheiro = perfilRepository.findByNomePerfilAndFlExclusaoFalse(TipoPerfilEnum.TRIL)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Perfil de usuário padrão não encontrado no sistema."));

        Usuario usuario = usuarioEntityConverter.fromCadastroDTO(dto);
        usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        usuario.setPerfil(perfilTrilheiro);
        usuario.setFlExclusao(Boolean.FALSE);

        usuario = usuarioRepository.save(usuario);
        return usuarioEntityConverter.toDTO(usuario);
    }

    public LoginResponseDTO autenticar(LoginRequestDTO dto) {
        Usuario usuario = usuarioRepository.buscarPorEmailAtivo(dto.getEmailLogin())
                .orElseThrow(() -> new NaoAutorizadoException("E-mail ou senha incorretos."));

        if (!passwordEncoder.matches(dto.getSenha(), usuario.getSenha())) {
            throw new NaoAutorizadoException("E-mail ou senha incorretos.");
        }

        String token = tokenService.gerarToken(usuario);
        return new LoginResponseDTO(
                token,
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmailLogin(),
                usuario.getPerfil().getNomePerfil().name()
        );
    }

    public UsuarioDTO buscarPorId(Long idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .filter(u -> !u.getFlExclusao())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado."));

        Usuario usuarioLogado = securityUtil.getUsuarioLogado();
        UsuarioDTO dto = usuarioEntityConverter.toDTO(usuario);

        // RN03 / RNF01 
        boolean isProprioUsuario = usuarioLogado.getId().equals(usuario.getId());
        boolean isResgateOuAdmin = securityUtil.isEquipeResgateOuAdmin();

        if (!isProprioUsuario && !isResgateOuAdmin) {
            dto.setEndereco(null);
        }

        return dto;
    }

    public UsuarioDTO buscarPerfilUsuarioLogado() {
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();
        return buscarPorId(usuarioLogado.getId());
    }
}
