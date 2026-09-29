package com.saferoute.api.business.resgate;

import com.saferoute.api.business.usuario.UsuarioEntityConverter;
import com.saferoute.api.business.usuario.UsuarioRepository;
import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.dto.EquipeResgateDTO;
import com.saferoute.api.dto.UsuarioDTO;
import com.saferoute.api.exception.NaoAutorizadoException;
import com.saferoute.api.exception.RecursoNaoEncontradoException;
import com.saferoute.api.model.EquipeResgate;
import com.saferoute.api.model.MembroEquipe;
import com.saferoute.api.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EquipeResgateService {

    @Autowired
    private EquipeResgateRepository equipeResgateRepository;

    @Autowired
    private MembroEquipeRepository membroEquipeRepository;

    @Autowired
    private EquipeResgateEntityConverter equipeResgateEntityConverter;

    @Autowired
    private UsuarioEntityConverter usuarioEntityConverter;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private SecurityUtil securityUtil;

    public List<EquipeResgateDTO> listarEquipesAtivas() {
        if (!securityUtil.isEquipeResgateOuAdmin()) {
            throw new NaoAutorizadoException("Acesso restrito a equipes de resgate");
        }
        List<EquipeResgate> equipes = equipeResgateRepository.listarEquipesAtivas();
        return equipes.stream().map(this::montarDTOCompleto).collect(Collectors.toList());
    }

    public EquipeResgateDTO buscarMinhaEquipe() {
        Long idUsuario = securityUtil.getIdUsuarioLogado();
        EquipeResgate equipe = equipeResgateRepository.buscarEquipeDoUsuario(idUsuario)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Você não está vinculado a nenhuma equipe de resgate"));

        return montarDTOCompleto(equipe);
    }

    public EquipeResgate buscarEntidadePorId(Long idEquipe) {
        return equipeResgateRepository.findById(idEquipe)
                .filter(e -> !e.getFlExclusao())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Equipe de resgate não encontrada"));
    }

    private EquipeResgateDTO montarDTOCompleto(EquipeResgate equipe) {
        EquipeResgateDTO dto = equipeResgateEntityConverter.toDTO(equipe);
        List<MembroEquipe> membros = membroEquipeRepository.findByEquipeIdAndFlExclusaoFalse(equipe.getId());
        List<UsuarioDTO> usuarios = membros.stream()
                .map(m -> usuarioEntityConverter.toDTO(m.getUsuario()))
                .collect(Collectors.toList());
        dto.setMembros(usuarios);
        return dto;
    }
}
