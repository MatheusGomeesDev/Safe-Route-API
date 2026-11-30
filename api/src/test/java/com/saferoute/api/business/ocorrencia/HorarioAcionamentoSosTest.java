package com.saferoute.api.business.ocorrencia;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

/** SOS enviado offline mantém o horário em que foi acionado no celular. */
class HorarioAcionamentoSosTest {

    @Test
    void usaHorarioDoCelularQuandoSosVemDaFilaOffline() {
        LocalDateTime acionadoNoModoAviao = LocalDateTime.now().minusMinutes(12);

        assertThat(OcorrenciaEmergenciaService.horarioAcionamento(acionadoNoModoAviao))
                .isEqualTo(acionadoNoModoAviao);
    }

    @Test
    void semHorarioInformadoUsaHorarioDoServidor() {
        LocalDateTime antes = LocalDateTime.now();

        assertThat(OcorrenciaEmergenciaService.horarioAcionamento(null)).isAfterOrEqualTo(antes);
    }

    @Test
    void horarioNoFuturoEhIgnorado() {
        LocalDateTime antes = LocalDateTime.now();

        assertThat(OcorrenciaEmergenciaService.horarioAcionamento(LocalDateTime.now().plusHours(2)))
                .isAfterOrEqualTo(antes)
                .isBefore(LocalDateTime.now().plusMinutes(1));
    }
}
