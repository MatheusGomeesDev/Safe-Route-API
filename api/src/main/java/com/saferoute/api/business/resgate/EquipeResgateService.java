package com.saferoute.api.business.resgate;

import com.saferoute.api.business.usuario.UsuarioEntityConverter;
import com.saferoute.api.business.usuario.UsuarioRepository;
import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.dto.EquipeResgateDTO;
import com.saferoute.api.dto.SolicitacaoMembroDTO;
import com.saferoute.api.dto.UsuarioDTO;
import com.saferoute.api.enums.StatusMembroEnum;
import com.saferoute.api.exception.NaoAutorizadoException;
import com.saferoute.api.exception.RecursoNaoEncontradoException;
import com.saferoute.api.exception.RegraNegocioException;
import com.saferoute.api.model.EquipeResgate;
import com.saferoute.api.model.MembroEquipe;
import com.saferoute.api.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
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

    // readOnly: montarDTOCompleto lê membro.getUsuario() (LAZY); sem transação a sessão já fechou
    @Transactional(readOnly = true)
    public List<EquipeResgateDTO> listarEquipesAtivas() {
        List<EquipeResgate> equipes = equipeResgateRepository.listarEquipesAtivas();
        return equipes.stream().map(this::montarDTOCompleto).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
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

    @Transactional
    public EquipeResgateDTO criarEquipe(String identificacaoEquipe) {
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();

        EquipeResgate equipe = new EquipeResgate();
        equipe.setIdentificacaoEquipe(identificacaoEquipe.trim());
        equipe.setUsuarioLider(usuarioLogado);
        equipe.setFlExclusao(Boolean.FALSE);
        equipe = equipeResgateRepository.save(equipe);

        return montarDTOCompleto(equipe);
    }

    @Transactional
    public SolicitacaoMembroDTO solicitarEntrada(Long idEquipe) {
        EquipeResgate equipe = buscarEntidadePorId(idEquipe);
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();

        MembroEquipe solicitacao = new MembroEquipe();
        solicitacao.setEquipe(equipe);
        solicitacao.setUsuario(usuarioLogado);
        solicitacao.setStatusMembro(StatusMembroEnum.PEND);
        solicitacao.setFlExclusao(Boolean.FALSE);

        try {
            solicitacao = membroEquipeRepository.save(solicitacao);
        } catch (DataIntegrityViolationException e) {
            throw new RegraNegocioException("Você já solicitou participação ou já é membro desta equipe.");
        }

        return montarSolicitacaoDTO(solicitacao);
    }

    @Transactional(readOnly = true)
    public List<SolicitacaoMembroDTO> listarSolicitacoesPendentes(Long idEquipe) {
        EquipeResgate equipe = buscarEntidadePorId(idEquipe);
        validarLiderOuStaff(equipe);

        List<MembroEquipe> pendentes = membroEquipeRepository
                .findByEquipeIdAndStatusMembroAndFlExclusaoFalse(idEquipe, StatusMembroEnum.PEND);
        return pendentes.stream().map(this::montarSolicitacaoDTO).collect(Collectors.toList());
    }

    @Transactional
    public SolicitacaoMembroDTO aprovarSolicitacao(Long idMembro) {
        MembroEquipe membro = buscarMembroPorId(idMembro);
        validarLiderOuStaff(membro.getEquipe());

        membro.setStatusMembro(StatusMembroEnum.APRO);
        membro = membroEquipeRepository.save(membro);
        return montarSolicitacaoDTO(membro);
    }

    @Transactional
    public SolicitacaoMembroDTO recusarSolicitacao(Long idMembro) {
        MembroEquipe membro = buscarMembroPorId(idMembro);
        validarLiderOuStaff(membro.getEquipe());

        membro.setStatusMembro(StatusMembroEnum.RECU);
        membro.setFlExclusao(Boolean.TRUE);
        membro = membroEquipeRepository.save(membro);
        return montarSolicitacaoDTO(membro);
    }

    private MembroEquipe buscarMembroPorId(Long idMembro) {
        return membroEquipeRepository.findById(idMembro)
                .filter(m -> !m.getFlExclusao())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Solicitação não encontrada."));
    }

    private void validarLiderOuStaff(EquipeResgate equipe) {
        if (securityUtil.isEquipeResgateOuAdmin()) {
            return;
        }
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();
        boolean isLider = equipe.getUsuarioLider() != null && equipe.getUsuarioLider().getId().equals(usuarioLogado.getId());
        if (!isLider) {
            throw new NaoAutorizadoException("Apenas o líder da equipe pode gerenciar solicitações de entrada.");
        }
    }

    private SolicitacaoMembroDTO montarSolicitacaoDTO(MembroEquipe membro) {
        SolicitacaoMembroDTO dto = new SolicitacaoMembroDTO();
        dto.setIdMembro(membro.getId());
        dto.setIdEquipe(membro.getEquipe().getId());
        dto.setIdentificacaoEquipe(membro.getEquipe().getIdentificacaoEquipe());
        dto.setIdUsuario(membro.getUsuario().getId());
        dto.setNomeUsuario(membro.getUsuario().getNome());
        dto.setStatusMembro(membro.getStatusMembro().name());
        dto.setDataCadastro(membro.getDataCadastro());
        return dto;
    }

    private EquipeResgateDTO montarDTOCompleto(EquipeResgate equipe) {
        EquipeResgateDTO dto = equipeResgateEntityConverter.toDTO(equipe);
        List<MembroEquipe> membros = membroEquipeRepository
                .findByEquipeIdAndStatusMembroAndFlExclusaoFalse(equipe.getId(), StatusMembroEnum.APRO);
        List<UsuarioDTO> usuarios = membros.stream()
                .map(m -> resumoMembro(m.getUsuario()))
                .collect(Collectors.toList());
        dto.setMembros(usuarios);
        return dto;
    }

    // RN03 / LGPD: a lista de equipes é visível a qualquer usuário autenticado, então cada membro
    // sai apenas com id, nome e perfil (sem e-mail, data de nascimento, cidade ou endereço).
    private UsuarioDTO resumoMembro(Usuario usuario) {
        UsuarioDTO resumo = new UsuarioDTO();
        resumo.setIdUsuario(usuario.getId());
        resumo.setNome(usuario.getNome());
        if (usuario.getPerfil() != null && usuario.getPerfil().getNomePerfil() != null) {
            resumo.setNomePerfil(usuario.getPerfil().getNomePerfil().name());
        }
        return resumo;
    }
}
