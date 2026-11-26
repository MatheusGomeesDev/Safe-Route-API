package com.saferoute.api.regras;

import com.saferoute.api.business.ocorrencia.OcorrenciaEmergenciaEntityConverter;
import com.saferoute.api.business.ocorrencia.OcorrenciaEmergenciaRepository;
import com.saferoute.api.business.ocorrencia.OcorrenciaEmergenciaService;
import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.dto.AtualizarStatusOcorrenciaDTO;
import com.saferoute.api.enums.StatusOcorrenciaEnum;
import com.saferoute.api.exception.NaoAutorizadoException;
import com.saferoute.api.exception.RegraNegocioException;
import com.saferoute.api.model.OcorrenciaEmergencia;
import com.saferoute.api.model.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** Ordem obrigatória dos status da ocorrência e acesso restrito por perfil aos dados da vítima. */
@ExtendWith(MockitoExtension.class)
class OcorrenciaRegrasTest {

    @Mock private OcorrenciaEmergenciaRepository repository;
    @Mock private OcorrenciaEmergenciaEntityConverter converter;
    @Mock private SecurityUtil securityUtil;
    @InjectMocks private OcorrenciaEmergenciaService service;

    @ParameterizedTest
    @CsvSource({"ABER,BUSC", "BUSC,LOCA", "LOCA,ENCE"})
    void transicaoNaOrdemEhAceita(StatusOcorrenciaEnum atual, StatusOcorrenciaEnum novo) {
        OcorrenciaEmergencia ocorrencia = ocorrencia(atual);
        when(securityUtil.isEquipeResgateOuAdmin()).thenReturn(true);
        when(securityUtil.getUsuarioLogado()).thenReturn(new Usuario());
        when(repository.findById(10L)).thenReturn(Optional.of(ocorrencia));
        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));

        service.atualizarStatusOcorrencia(10L, status(novo.name()));

        assertThat(ocorrencia.getStatusOcorrencia()).isEqualTo(novo);
    }

    @ParameterizedTest
    @CsvSource({"ABER,LOCA", "ABER,ENCE", "BUSC,ABER", "LOCA,BUSC", "ENCE,ABER"})
    void transicaoForaDaOrdemEhRecusada(StatusOcorrenciaEnum atual, StatusOcorrenciaEnum novo) {
        when(securityUtil.isEquipeResgateOuAdmin()).thenReturn(true);
        when(repository.findById(10L)).thenReturn(Optional.of(ocorrencia(atual)));

        assertThatThrownBy(() -> service.atualizarStatusOcorrencia(10L, status(novo.name())))
                .isInstanceOf(RegraNegocioException.class);
        verify(repository, never()).save(any());
    }

    @Test
    void trilheiroNaoAlteraStatus() {
        when(securityUtil.isEquipeResgateOuAdmin()).thenReturn(false);

        assertThatThrownBy(() -> service.atualizarStatusOcorrencia(10L, status("BUSC")))
                .isInstanceOf(NaoAutorizadoException.class);
    }

    @Test
    void trilheiroNaoListaOcorrenciasComDadosDaVitima() {
        when(securityUtil.isEquipeResgateOuAdmin()).thenReturn(false);

        assertThatThrownBy(() -> service.listarOcorrenciasAtivas()).isInstanceOf(NaoAutorizadoException.class);
        verify(repository, never()).listarOcorrenciasAtivas();
    }

    @Test
    void trilheiroSemEquipeNaoVeDetalhes() {
        when(securityUtil.podeAtuarNaBusca()).thenReturn(false);

        assertThatThrownBy(() -> service.buscarDetalhesOcorrencia(10L)).isInstanceOf(NaoAutorizadoException.class);
    }

    private OcorrenciaEmergencia ocorrencia(StatusOcorrenciaEnum status) {
        OcorrenciaEmergencia o = new OcorrenciaEmergencia();
        o.setId(10L);
        o.setStatusOcorrencia(status);
        o.setFlExclusao(Boolean.FALSE);
        return o;
    }

    private AtualizarStatusOcorrenciaDTO status(String novo) {
        AtualizarStatusOcorrenciaDTO dto = new AtualizarStatusOcorrenciaDTO();
        dto.setNovoStatus(novo);
        return dto;
    }
}
