package com.saferoute.api.business.atividade;

import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.dto.AtividadeCadastroDTO;
import com.saferoute.api.dto.AtividadeDTO;
import com.saferoute.api.dto.TempoMedioTrilhaDTO;
import com.saferoute.api.enums.StatusAtividadeEnum;
import com.saferoute.api.exception.NaoAutorizadoException;
import com.saferoute.api.exception.RecursoNaoEncontradoException;
import com.saferoute.api.exception.RegraNegocioException;
import com.saferoute.api.model.Atividade;
import com.saferoute.api.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AtividadeService {

    @Autowired
    private AtividadeRepository atividadeRepository;

    @Autowired
    private AtividadeEntityConverter atividadeEntityConverter;

    @Autowired
    private SecurityUtil securityUtil;

    // RF03
    @Transactional
    public AtividadeDTO prepararAtividade(AtividadeCadastroDTO dto) {
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();

        if (dto.getPrevisaoRetorno().isBefore(dto.getHorarioInicio())) {
            throw new RegraNegocioException("A previsão de retorno deve ser posterior ao horário de início da atividade.");
        }

        Optional<Atividade> atividadeAtiva = atividadeRepository.buscarAtividadeAtivaPorUsuario(usuarioLogado.getId());
        if (atividadeAtiva.isPresent()) {
            throw new RegraNegocioException("Você já possui uma atividade em andamento (" + atividadeAtiva.get().getTrilhaRegiao() + "). Finalize-a antes de iniciar uma nova.");
        }

        Atividade atividade = atividadeEntityConverter.fromCadastroDTO(dto);
        atividade.setUsuario(usuarioLogado);
        atividade.setStatusAtividade(StatusAtividadeEnum.PREP);
        atividade.setFlExclusao(Boolean.FALSE);

        atividade = atividadeRepository.save(atividade);
        return atividadeEntityConverter.toDTO(atividade);
    }

    @Transactional
    public AtividadeDTO iniciarAtividade(Long idAtividade) {
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();
        Atividade atividade = buscarEntidadePorId(idAtividade);

        if (!atividade.getUsuario().getId().equals(usuarioLogado.getId())) {
            throw new NaoAutorizadoException("Você não tem permissão para iniciar esta atividade.");
        }

        if (atividade.getStatusAtividade() != StatusAtividadeEnum.PREP) {
            throw new RegraNegocioException("Apenas atividades previamente preparadas podem ser iniciadas.");
        }

        // O horário informado no preparo é só o planejado: o cronômetro do app e o tempo
        // médio da trilha (RN09) contam a partir do início real, que é agora.
        atividade.setHorarioInicio(LocalDateTime.now());
        atividade.setStatusAtividade(StatusAtividadeEnum.INCD);
        atividade = atividadeRepository.save(atividade);
        return atividadeEntityConverter.toDTO(atividade);
    }

    @Transactional
    public AtividadeDTO finalizarAtividade(Long idAtividade) {
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();
        Atividade atividade = buscarEntidadePorId(idAtividade);

        if (!atividade.getUsuario().getId().equals(usuarioLogado.getId())) {
            throw new NaoAutorizadoException("Você não tem permissão para finalizar esta atividade.");
        }

        if (atividade.getStatusAtividade() != StatusAtividadeEnum.INCD) {
            throw new RegraNegocioException("Apenas atividades em andamento podem ser finalizadas.");
        }

        atividade.setStatusAtividade(StatusAtividadeEnum.FINA);
        atividade.setHorarioFim(LocalDateTime.now());
        atividade = atividadeRepository.save(atividade);
        return atividadeEntityConverter.toDTO(atividade);
    }

    @Transactional(readOnly = true)
    public List<AtividadeDTO> listarHistoricoUsuarioLogado() {
        Long idUsuario = securityUtil.getIdUsuarioLogado();
        List<Atividade> atividades = atividadeRepository.listarHistoricoPorUsuario(idUsuario);
        return atividadeEntityConverter.toDTOList(atividades);
    }

    @Transactional(readOnly = true)
    public AtividadeDTO buscarAtividadeAtivaUsuarioLogado() {
        Long idUsuario = securityUtil.getIdUsuarioLogado();
        Optional<Atividade> ativa = atividadeRepository.buscarAtividadeAtivaPorUsuario(idUsuario);
        return ativa.map(atividadeEntityConverter::toDTO).orElse(null);
    }

    @Transactional(readOnly = true)
    public AtividadeDTO buscarPorId(Long idAtividade) {
        Atividade atividade = buscarEntidadePorId(idAtividade);
        boolean isDono = atividade.getUsuario().getId().equals(securityUtil.getIdUsuarioLogado());
        if (!isDono && !securityUtil.podeAtuarNaBusca()) {
            throw new NaoAutorizadoException("Você não possui permissão para visualizar esta atividade.");
        }
        return atividadeEntityConverter.toDTO(atividade);
    }

    @Transactional(readOnly = true)
    public Atividade buscarEntidadePorId(Long idAtividade) {
        return atividadeRepository.findById(idAtividade)
                .filter(a -> !a.getFlExclusao())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Atividade não encontrada."));
    }

    // RN09 / RF18
    public TempoMedioTrilhaDTO consultarTempoMedioHistorico(String trilhaRegiao) {
        if (trilhaRegiao == null || trilhaRegiao.trim().isEmpty()) {
            return new TempoMedioTrilhaDTO("", false, null, null, 0L);
        }

        List<Atividade> concluidas = atividadeRepository.listarFinalizadasPorTrilhaRegiao(trilhaRegiao.trim());
        if (concluidas.isEmpty()) {
            return new TempoMedioTrilhaDTO(trilhaRegiao, false, null, null, 0L);
        }

        long somaMinutos = 0;
        long totalValidas = 0;

        for (Atividade a : concluidas) {
            // horarioFim é o término real; atividades finalizadas antes do V005 caem na data de alteração.
            LocalDateTime fim = a.getHorarioFim() != null ? a.getHorarioFim() : a.getDataAlteracao();
            if (a.getHorarioInicio() != null && fim != null) {
                long minutos = Duration.between(a.getHorarioInicio(), fim).toMinutes();
                if (minutos > 0) {
                    somaMinutos += minutos;
                    totalValidas++;
                }
            }
        }

        if (totalValidas == 0) {
            return new TempoMedioTrilhaDTO(trilhaRegiao, false, null, null, 0L);
        }

        long mediaMinutos = somaMinutos / totalValidas;
        long horas = mediaMinutos / 60;
        long minutosRestantes = mediaMinutos % 60;
        String formatado = (horas > 0 ? horas + "h " : "") + minutosRestantes + "min";

        return new TempoMedioTrilhaDTO(trilhaRegiao, true, mediaMinutos, formatado, totalValidas);
    }
}
