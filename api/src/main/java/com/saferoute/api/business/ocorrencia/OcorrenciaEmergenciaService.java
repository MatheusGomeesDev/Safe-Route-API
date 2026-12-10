package com.saferoute.api.business.ocorrencia;

import com.saferoute.api.business.atividade.AtividadeRepository;
import com.saferoute.api.business.atividade.AtividadeService;
import com.saferoute.api.business.contato.ContatoEmergenciaService;
import com.saferoute.api.business.localizacao.LocalizacaoGpsService;
import com.saferoute.api.business.setor.SetorBuscaEntityConverter;
import com.saferoute.api.business.setor.SetorBuscaRepository;
import com.saferoute.api.business.usuario.UsuarioRepository;
import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.dto.AtualizarStatusOcorrenciaDTO;
import com.saferoute.api.dto.ContatoEmergenciaDTO;
import com.saferoute.api.dto.LocalizacaoGpsDTO;
import com.saferoute.api.dto.OcorrenciaDetalheDTO;
import com.saferoute.api.dto.OcorrenciaEmergenciaCadastroDTO;
import com.saferoute.api.dto.OcorrenciaEmergenciaDTO;
import com.saferoute.api.enums.StatusAtividadeEnum;
import com.saferoute.api.enums.StatusOcorrenciaEnum;
import com.saferoute.api.exception.NaoAutorizadoException;
import com.saferoute.api.exception.RecursoNaoEncontradoException;
import com.saferoute.api.exception.RegraNegocioException;
import com.saferoute.api.model.Atividade;
import com.saferoute.api.model.OcorrenciaEmergencia;
import com.saferoute.api.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OcorrenciaEmergenciaService {

    @Autowired
    private OcorrenciaEmergenciaRepository ocorrenciaEmergenciaRepository;

    @Autowired
    private OcorrenciaEmergenciaEntityConverter ocorrenciaEmergenciaEntityConverter;

    @Autowired
    private AtividadeRepository atividadeRepository;

    @Autowired
    private AtividadeService atividadeService;

    @Autowired
    private LocalizacaoGpsService localizacaoGpsService;

    @Autowired
    private ContatoEmergenciaService contatoEmergenciaService;

    @Autowired
    private SetorBuscaRepository setorBuscaRepository;

    @Autowired
    private SetorBuscaEntityConverter setorBuscaEntityConverter;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private SecurityUtil securityUtil;

    @Transactional
    public OcorrenciaEmergenciaDTO acionarEmergencia(OcorrenciaEmergenciaCadastroDTO dto) {
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();

        if (dto.getLatitudeEmergencia() == null || dto.getLongitudeEmergencia() == null) {
            throw new RegraNegocioException("O alerta de emergência só pode ser enviado com coordenadas válidas de localização.");
        }

        Atividade atividade = atividadeRepository.findById(dto.getIdAtividade())
                .filter(a -> !a.getFlExclusao())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Atividade não encontrada."));

        if (!atividade.getUsuario().getId().equals(usuarioLogado.getId())) {
            throw new NaoAutorizadoException("Você não possui permissão para acionar o alerta de emergência desta atividade.");
        }

        if (atividade.getStatusAtividade() != StatusAtividadeEnum.INCD) {
            throw new RegraNegocioException("É necessário que a atividade esteja em andamento para acionar o alerta de emergência.");
        }

        Optional<OcorrenciaEmergencia> existente = ocorrenciaEmergenciaRepository.buscarOcorrenciaAtivaPorAtividade(atividade.getId());
        if (existente.isPresent()) {
            return ocorrenciaEmergenciaEntityConverter.toDTO(existente.get());
        }

        OcorrenciaEmergencia ocorrencia = new OcorrenciaEmergencia();
        ocorrencia.setAtividade(atividade);
        ocorrencia.setLatitudeEmergencia(dto.getLatitudeEmergencia());
        ocorrencia.setLongitudeEmergencia(dto.getLongitudeEmergencia());
        ocorrencia.setDataHoraAcionamento(horarioAcionamento(dto.getDataHoraAcionamento()));
        ocorrencia.setStatusOcorrencia(StatusOcorrenciaEnum.ABER);
        ocorrencia.setObservacoes(dto.getObservacoes());
        ocorrencia.setFlExclusao(Boolean.FALSE);

        ocorrencia = ocorrenciaEmergenciaRepository.save(ocorrencia);

        try {
            LocalizacaoGpsDTO gpsDTO = new LocalizacaoGpsDTO();
            gpsDTO.setIdAtividade(atividade.getId());
            gpsDTO.setLatitude(dto.getLatitudeEmergencia());
            gpsDTO.setLongitude(dto.getLongitudeEmergencia());
            gpsDTO.setDataHoraRegistro(ocorrencia.getDataHoraAcionamento());
            gpsDTO.setSincronizado(Boolean.TRUE);
            localizacaoGpsService.registrarLocalizacao(gpsDTO);
        } catch (Exception ignored) {
        }

        return ocorrenciaEmergenciaEntityConverter.toDTO(ocorrencia);
    }

    /**
     * SOS enviado offline chega depois: vale o horário em que foi acionado no celular.
     * Sem horário, ou com horário no futuro (relógio do aparelho adiantado), usa o do servidor.
     */
    static LocalDateTime horarioAcionamento(LocalDateTime informado) {
        LocalDateTime agora = LocalDateTime.now();
        if (informado == null || informado.isAfter(agora)) {
            return agora;
        }
        return informado;
    }

    public List<OcorrenciaEmergenciaDTO> listarOcorrenciasAtivas() {
        if (!securityUtil.isEquipeResgateOuAdmin()) {
            throw new NaoAutorizadoException("Acesso restrito a membros autorizados da equipe de resgate.");
        }
        List<OcorrenciaEmergencia> lista = ocorrenciaEmergenciaRepository.listarOcorrenciasAtivas();
        return ocorrenciaEmergenciaEntityConverter.toDTOList(lista);
    }

    public List<OcorrenciaEmergenciaDTO> listarOcorrenciasAtivasPublico() {
        List<OcorrenciaEmergencia> lista = ocorrenciaEmergenciaRepository.listarOcorrenciasAtivas();
        return ocorrenciaEmergenciaEntityConverter.toDTOList(lista);
    }

    public OcorrenciaDetalheDTO buscarDetalhesOcorrencia(Long idOcorrencia) {
        if (!securityUtil.podeAtuarNaBusca()) {
            throw new NaoAutorizadoException("Acesso restrito a membros autorizados da equipe de resgate.");
        }

        OcorrenciaEmergencia ocorrencia = ocorrenciaEmergenciaRepository.buscarPorIdComDetalhes(idOcorrencia)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ocorrência não encontrada."));

        OcorrenciaDetalheDTO detalhe = new OcorrenciaDetalheDTO();
        detalhe.setIdOcorrencia(ocorrencia.getId());
        detalhe.setStatusOcorrencia(ocorrencia.getStatusOcorrencia().name());
        detalhe.setDataHoraAcionamento(ocorrencia.getDataHoraAcionamento());
        detalhe.setLatitudeEmergencia(ocorrencia.getLatitudeEmergencia());
        detalhe.setLongitudeEmergencia(ocorrencia.getLongitudeEmergencia());
        detalhe.setObservacoes(ocorrencia.getObservacoes());

        // Dados da vítima e endereço (liberado durante ocorrência ativa para equipe autorizada)
        Usuario vitima = ocorrencia.getAtividade().getUsuario();
        detalhe.setIdVitima(vitima.getId());
        detalhe.setNomeVitima(vitima.getNome());
        detalhe.setEmailVitima(vitima.getEmailLogin());
        detalhe.setEnderecoVitima(vitima.getEndereco());

        // Contatos de emergência
        List<ContatoEmergenciaDTO> contatos = contatoEmergenciaService.listarContatosPorUsuario(vitima.getId());
        detalhe.setContatosEmergencia(contatos);

        // Atividade
        detalhe.setAtividade(atividadeService.buscarPorId(ocorrencia.getAtividade().getId()));

        // Última localização
        try {
            detalhe.setUltimaLocalizacao(localizacaoGpsService.buscarUltimaLocalizacaoPorAtividade(ocorrencia.getAtividade().getId()));
        } catch (Exception ignored) {
        }

        // Setores da ocorrência
        detalhe.setSetores(setorBuscaEntityConverter.toDTOList(setorBuscaRepository.listarPorOcorrencia(idOcorrencia)));

        return detalhe;
    }

    @Transactional
    public OcorrenciaEmergenciaDTO atualizarStatusOcorrencia(Long idOcorrencia, AtualizarStatusOcorrenciaDTO dto) {
        if (!securityUtil.isEquipeResgateOuAdmin()) {
            throw new NaoAutorizadoException("Apenas membros autorizados da Equipe de Resgate podem alterar o status da ocorrência.");
        }

        OcorrenciaEmergencia ocorrencia = ocorrenciaEmergenciaRepository.findById(idOcorrencia)
                .filter(o -> !o.getFlExclusao())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ocorrência não encontrada."));

        StatusOcorrenciaEnum novoStatus;
        try {
            novoStatus = StatusOcorrenciaEnum.valueOf(dto.getNovoStatus().toUpperCase().trim());
        } catch (IllegalArgumentException e) {
            throw new RegraNegocioException("Status de ocorrência inválido: " + dto.getNovoStatus());
        }

        StatusOcorrenciaEnum statusAtual = ocorrencia.getStatusOcorrencia();
        validarTransicaoStatus(statusAtual, novoStatus);

        ocorrencia.setStatusOcorrencia(novoStatus);
        if (dto.getObservacoes() != null && !dto.getObservacoes().isBlank()) {
            ocorrencia.setObservacoes(dto.getObservacoes());
        }
        ocorrencia.setUsuarioResponsavel(securityUtil.getUsuarioLogado());

        ocorrencia = ocorrenciaEmergenciaRepository.save(ocorrencia);
        return ocorrenciaEmergenciaEntityConverter.toDTO(ocorrencia);
    }

    private void validarTransicaoStatus(StatusOcorrenciaEnum atual, StatusOcorrenciaEnum novo) {
        if (atual == novo) {
            return;
        }

        boolean transicaoValida = false;
        switch (atual) {
            case ABER:
                transicaoValida = (novo == StatusOcorrenciaEnum.BUSC);
                break;
            case BUSC:
                transicaoValida = (novo == StatusOcorrenciaEnum.LOCA);
                break;
            case LOCA:
                transicaoValida = (novo == StatusOcorrenciaEnum.ENCE);
                break;
            case ENCE:
                transicaoValida = false;
                break;
        }

        if (!transicaoValida) {
            throw new RegraNegocioException("Transição de status inválida. A ordem obrigatória do atendimento é: Aberta -> Em Busca -> Vítima Localizada -> Encerrada.");
        }
    }
}
