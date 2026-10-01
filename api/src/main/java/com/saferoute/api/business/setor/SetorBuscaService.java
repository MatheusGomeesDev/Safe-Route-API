package com.saferoute.api.business.setor;

import com.saferoute.api.business.ocorrencia.OcorrenciaEmergenciaRepository;
import com.saferoute.api.business.resgate.EquipeResgateRepository;
import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.dto.SetorBuscaDTO;
import com.saferoute.api.enums.StatusSetorEnum;
import com.saferoute.api.exception.NaoAutorizadoException;
import com.saferoute.api.exception.RecursoNaoEncontradoException;
import com.saferoute.api.exception.RegraNegocioException;
import com.saferoute.api.model.EquipeResgate;
import com.saferoute.api.model.OcorrenciaEmergencia;
import com.saferoute.api.model.SetorBusca;
import com.saferoute.api.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class SetorBuscaService {

    private static final int CELL_SIZE_M = 100;

    @Autowired
    private SetorBuscaRepository setorBuscaRepository;

    @Autowired
    private SetorBuscaEntityConverter setorBuscaEntityConverter;

    @Autowired
    private OcorrenciaEmergenciaRepository ocorrenciaEmergenciaRepository;

    @Autowired
    private EquipeResgateRepository equipeResgateRepository;

    @Autowired
    private SecurityUtil securityUtil;

    @Transactional
    public ResultadoAtivacaoSetor ativarSetor(Long idOcorrencia, Integer linha, Integer coluna) {
        if (!securityUtil.isEquipeResgateOuAdmin()) {
            throw new NaoAutorizadoException("Apenas membros da equipe de resgate podem ativar setores de busca.");
        }

        OcorrenciaEmergencia ocorrencia = ocorrenciaEmergenciaRepository.findById(idOcorrencia)
                .filter(o -> !o.getFlExclusao())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ocorrência não encontrada."));

        Optional<SetorBusca> existente = setorBuscaRepository.buscarPorOcorrenciaLinhaColuna(idOcorrencia, linha, coluna);
        if (existente.isPresent()) {
            return new ResultadoAtivacaoSetor(setorBuscaEntityConverter.toDTO(existente.get()), false);
        }

        SetorBusca novo = new SetorBusca();
        novo.setOcorrencia(ocorrencia);
        novo.setLinha(linha);
        novo.setColuna(coluna);
        novo.setStatusSetor(StatusSetorEnum.NAOV);
        novo.setFlExclusao(Boolean.FALSE);

        try {
            novo = setorBuscaRepository.save(novo);
        } catch (DataIntegrityViolationException e) {
            SetorBusca vencedora = setorBuscaRepository.buscarPorOcorrenciaLinhaColuna(idOcorrencia, linha, coluna)
                    .orElseThrow(() -> e);
            return new ResultadoAtivacaoSetor(setorBuscaEntityConverter.toDTO(vencedora), false);
        }
        return new ResultadoAtivacaoSetor(setorBuscaEntityConverter.toDTO(novo), true);
    }

    public List<SetorBuscaDTO> listarSetoresPorOcorrencia(Long idOcorrencia) {
        if (!securityUtil.isEquipeResgateOuAdmin()) {
            throw new NaoAutorizadoException("Acesso restrito a membros da equipe de resgate.");
        }
        List<SetorBusca> setores = setorBuscaRepository.listarPorOcorrencia(idOcorrencia);
        return setorBuscaEntityConverter.toDTOList(setores);
    }

    @Transactional
    public SetorBuscaDTO assumirSetor(Long idSetor, Long idEquipe) {
        if (!securityUtil.isEquipeResgateOuAdmin()) {
            throw new NaoAutorizadoException("Apenas membros da equipe de resgate podem assumir setores de busca.");
        }

        SetorBusca setor = buscarEntidadePorId(idSetor);
        EquipeResgate equipe = resolverEquipe(idEquipe);

        if (setor.getStatusSetor() != StatusSetorEnum.NAOV) {
            throw new RegraNegocioException("Apenas setores com status 'Não Verificado' podem ser assumidos por uma equipe.");
        }

        setor.setEquipe(equipe);
        setor.setStatusSetor(StatusSetorEnum.BUSC);

        setor = setorBuscaRepository.save(setor);
        return setorBuscaEntityConverter.toDTO(setor);
    }

    @Transactional
    public SetorBuscaDTO atualizarStatusSetor(Long idSetor, String novoStatusStr) {
        if (!securityUtil.isEquipeResgateOuAdmin()) {
            throw new NaoAutorizadoException("Apenas membros da equipe de resgate podem atualizar o status do setor.");
        }

        SetorBusca setor = buscarEntidadePorId(idSetor);
        StatusSetorEnum novoStatus;
        try {
            novoStatus = StatusSetorEnum.valueOf(novoStatusStr.toUpperCase().trim());
        } catch (IllegalArgumentException e) {
            throw new RegraNegocioException("Status de setor inválido: " + novoStatusStr);
        }

        StatusSetorEnum statusAtual = setor.getStatusSetor();
        validarTransicaoSetor(statusAtual, novoStatus);

        if (statusAtual == StatusSetorEnum.BUSC && !securityUtil.isAdmin()) {
            Long idEquipeCaller = resolverEquipe(null).getId();
            if (setor.getEquipe() == null || !setor.getEquipe().getId().equals(idEquipeCaller)) {
                throw new RegraNegocioException("Apenas a equipe responsável pelo setor pode concluí-lo.");
            }
        }

        setor.setStatusSetor(novoStatus);
        setor = setorBuscaRepository.save(setor);
        return setorBuscaEntityConverter.toDTO(setor);
    }

    private EquipeResgate resolverEquipe(Long idEquipe) {
        if (idEquipe != null && idEquipe > 0) {
            EquipeResgate equipe = equipeResgateRepository.findById(idEquipe)
                    .filter(e -> !e.getFlExclusao())
                    .orElse(null);
            if (equipe != null) {
                return equipe;
            }
        }

        Usuario usuarioLogado = securityUtil.getUsuarioLogado();
        return equipeResgateRepository.buscarEquipeDoUsuario(usuarioLogado.getId())
                .orElseGet(() -> {
                    EquipeResgate nova = new EquipeResgate();
                    nova.setIdentificacaoEquipe("Equipe SAR Alpha (" + usuarioLogado.getNome() + ")");
                    nova.setUsuarioLider(usuarioLogado);
                    nova.setFlExclusao(Boolean.FALSE);
                    return equipeResgateRepository.save(nova);
                });
    }

    private void validarTransicaoSetor(StatusSetorEnum atual, StatusSetorEnum novo) {
        if (atual == novo) {
            return;
        }

        boolean transicaoValida = false;
        if (atual == StatusSetorEnum.NAOV && novo == StatusSetorEnum.BUSC) {
            transicaoValida = true;
        } else if (atual == StatusSetorEnum.BUSC && novo == StatusSetorEnum.VERI) {
            transicaoValida = true;
        }

        if (!transicaoValida) {
            throw new RegraNegocioException("Transição de status inválida para o setor. O fluxo obrigatório é: Não Verificado -> Em Busca -> Verificado.");
        }
    }

    private SetorBusca buscarEntidadePorId(Long idSetor) {
        return setorBuscaRepository.findById(idSetor)
                .filter(s -> !s.getFlExclusao())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Setor de busca não encontrado."));
    }

    public static class ResultadoAtivacaoSetor {
        private final SetorBuscaDTO setor;
        private final boolean criado;

        public ResultadoAtivacaoSetor(SetorBuscaDTO setor, boolean criado) {
            this.setor = setor;
            this.criado = criado;
        }

        public SetorBuscaDTO getSetor() {
            return setor;
        }

        public boolean isCriado() {
            return criado;
        }
    }
}
