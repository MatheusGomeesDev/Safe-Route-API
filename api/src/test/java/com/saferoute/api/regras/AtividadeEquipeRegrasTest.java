package com.saferoute.api.regras;

import com.saferoute.api.business.atividade.AtividadeEntityConverter;
import com.saferoute.api.business.atividade.AtividadeRepository;
import com.saferoute.api.business.atividade.AtividadeService;
import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.enums.StatusAtividadeEnum;
import com.saferoute.api.enums.StatusMembroEnum;
import com.saferoute.api.model.Atividade;
import com.saferoute.api.model.MembroEquipe;
import com.saferoute.api.model.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/** Finalizar atividade grava horarioFim; novo membro de equipe começa pendente. */
@ExtendWith(MockitoExtension.class)
class AtividadeEquipeRegrasTest {

    @Mock private AtividadeRepository atividadeRepository;
    @Mock private AtividadeEntityConverter converter;
    @Mock private SecurityUtil securityUtil;
    @InjectMocks private AtividadeService atividadeService;

    @Test
    void finalizarAtividadeGravaHorarioFim() {
        Usuario dono = new Usuario();
        dono.setId(1L);
        Atividade atividade = new Atividade();
        atividade.setId(3L);
        atividade.setUsuario(dono);
        atividade.setStatusAtividade(StatusAtividadeEnum.INCD);
        atividade.setFlExclusao(Boolean.FALSE);
        when(securityUtil.getUsuarioLogado()).thenReturn(dono);
        when(atividadeRepository.findById(3L)).thenReturn(Optional.of(atividade));
        when(atividadeRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        LocalDateTime antes = LocalDateTime.now();
        atividadeService.finalizarAtividade(3L);

        assertThat(atividade.getStatusAtividade()).isEqualTo(StatusAtividadeEnum.FINA);
        assertThat(atividade.getHorarioFim()).isNotNull().isAfterOrEqualTo(antes);
    }

    @Test
    void iniciarAtividadeUsaHorarioRealEmVezDoPlanejado() {
        Usuario dono = new Usuario();
        dono.setId(1L);
        Atividade atividade = new Atividade();
        atividade.setId(4L);
        atividade.setUsuario(dono);
        atividade.setStatusAtividade(StatusAtividadeEnum.PREP);
        atividade.setFlExclusao(Boolean.FALSE);
        atividade.setHorarioInicio(LocalDateTime.now().minusHours(5)); // planejado bem antes
        when(securityUtil.getUsuarioLogado()).thenReturn(dono);
        when(atividadeRepository.findById(4L)).thenReturn(Optional.of(atividade));
        when(atividadeRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        LocalDateTime antes = LocalDateTime.now();
        atividadeService.iniciarAtividade(4L);

        assertThat(atividade.getStatusAtividade()).isEqualTo(StatusAtividadeEnum.INCD);
        assertThat(atividade.getHorarioInicio()).isAfterOrEqualTo(antes);
    }

    @Test
    void novoMembroDeEquipeComecaPendente() {
        assertThat(new MembroEquipe().getStatusMembro()).isEqualTo(StatusMembroEnum.PEND);
    }
}
