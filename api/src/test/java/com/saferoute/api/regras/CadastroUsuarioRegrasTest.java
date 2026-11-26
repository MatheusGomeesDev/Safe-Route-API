package com.saferoute.api.regras;

import com.saferoute.api.business.perfil.PerfilRepository;
import com.saferoute.api.business.usuario.UsuarioEntityConverter;
import com.saferoute.api.business.usuario.UsuarioRepository;
import com.saferoute.api.business.usuario.UsuarioService;
import com.saferoute.api.dto.UsuarioCadastroDTO;
import com.saferoute.api.enums.TipoPerfilEnum;
import com.saferoute.api.exception.RegraNegocioException;
import com.saferoute.api.model.Perfil;
import com.saferoute.api.model.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** O cadastro público só cria Trilheiro; nunca Equipe de Resgate ou Administrador. */
@ExtendWith(MockitoExtension.class)
class CadastroUsuarioRegrasTest {

    @Mock private UsuarioRepository usuarioRepository;
    @Mock private PerfilRepository perfilRepository;
    @Mock private UsuarioEntityConverter converter;
    @Mock private PasswordEncoder passwordEncoder;
    @InjectMocks private UsuarioService service;

    @ParameterizedTest
    @ValueSource(strings = {"RESG", "ADMN", "resgate"})
    void cadastroPublicoNaoCriaPerfilPrivilegiado(String perfil) {
        UsuarioCadastroDTO dto = dto();
        dto.setPerfilDesejado(perfil);

        assertThatThrownBy(() -> service.cadastrarUsuario(dto)).isInstanceOf(RegraNegocioException.class);
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    void cadastroPublicoCriaTrilheiro() {
        Perfil tril = new Perfil();
        tril.setNomePerfil(TipoPerfilEnum.TRIL);
        when(usuarioRepository.existsByEmailLoginAndFlExclusaoFalse("ana@teste.com")).thenReturn(false);
        when(perfilRepository.findByNomePerfilAndFlExclusaoFalse(TipoPerfilEnum.TRIL)).thenReturn(Optional.of(tril));
        when(converter.fromCadastroDTO(any())).thenReturn(new Usuario());
        when(usuarioRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        service.cadastrarUsuario(dto());

        ArgumentCaptor<Usuario> salvo = ArgumentCaptor.forClass(Usuario.class);
        verify(usuarioRepository).save(salvo.capture());
        assertThat(salvo.getValue().getPerfil().getNomePerfil()).isEqualTo(TipoPerfilEnum.TRIL);
    }

    private UsuarioCadastroDTO dto() {
        UsuarioCadastroDTO dto = new UsuarioCadastroDTO();
        dto.setNome("Ana");
        dto.setEmailLogin("ana@teste.com");
        dto.setSenha("senha123");
        return dto;
    }
}
