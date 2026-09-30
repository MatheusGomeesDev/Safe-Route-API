package com.saferoute.api.business.setor;

import com.saferoute.api.business.ocorrencia.OcorrenciaEmergenciaRepository;
import com.saferoute.api.business.resgate.EquipeResgateRepository;
import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.dto.DividirSetoresDTO;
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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class SetorBuscaService {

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
    public List<SetorBuscaDTO> dividirAreaEmSetores(DividirSetoresDTO dto) {
        if (!securityUtil.isEquipeResgateOuAdmin()) {
            throw new NaoAutorizadoException("Apenas membros da equipe de resgate podem dividir a área de busca.");
        }

        OcorrenciaEmergencia ocorrencia = ocorrenciaEmergenciaRepository.findById(dto.getIdOcorrencia())
                .filter(o -> !o.getFlExclusao())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ocorrência não encontrada."));

        List<SetorBusca> criados = new ArrayList<>();
        for (String bloco : dto.getCodigosBlocos()) {
            if (bloco != null && !bloco.trim().isEmpty()) {
                SetorBusca setor = new SetorBusca();
                setor.setOcorrencia(ocorrencia);
                setor.setCodigoBloco(bloco.trim().toUpperCase());
                setor.setStatusSetor(StatusSetorEnum.NAOV);
                setor.setFlExclusao(Boolean.FALSE);
                criados.add(setor);
            }
        }

        criados = setorBuscaRepository.saveAll(criados);
        return setorBuscaEntityConverter.toDTOList(criados);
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
        
        EquipeResgate equipe = null;
        if (idEquipe != null && idEquipe > 0) {
            equipe = equipeResgateRepository.findById(idEquipe)
                    .filter(e -> !e.getFlExclusao())
                    .orElse(null);
        }

        if (equipe == null) {
            Usuario usuarioLogado = securityUtil.getUsuarioLogado();
            equipe = equipeResgateRepository.buscarEquipeDoUsuario(usuarioLogado.getId())
                    .orElseGet(() -> {
                        List<EquipeResgate> ativas = equipeResgateRepository.listarEquipesAtivas();
                        if (!ativas.isEmpty()) {
                            return ativas.get(0);
                        }
                        EquipeResgate nova = new EquipeResgate();
                        nova.setIdentificacaoEquipe("Equipe SAR Alpha (" + usuarioLogado.getNome() + ")");
                        nova.setUsuarioLider(usuarioLogado);
                        nova.setFlExclusao(Boolean.FALSE);
                        return equipeResgateRepository.save(nova);
                    });
        }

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

        setor.setStatusSetor(novoStatus);
        setor = setorBuscaRepository.save(setor);
        return setorBuscaEntityConverter.toDTO(setor);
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
}
