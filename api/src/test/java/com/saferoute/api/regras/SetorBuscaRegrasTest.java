package com.saferoute.api.regras;

import com.saferoute.api.business.ocorrencia.OcorrenciaEmergenciaRepository;
import com.saferoute.api.business.resgate.EquipeResgateRepository;
import com.saferoute.api.business.setor.SetorBuscaEntityConverter;
import com.saferoute.api.business.setor.SetorBuscaRepository;
import com.saferoute.api.business.setor.SetorBuscaService;
import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.enums.StatusSetorEnum;
import com.saferoute.api.exception.NaoAutorizadoException;
import com.saferoute.api.exception.RegraNegocioException;
import com.saferoute.api.model.EquipeResgate;
import com.saferoute.api.model.OcorrenciaEmergencia;
import com.saferoute.api.model.SetorBusca;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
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

/** Setor não é duplicado e segue Não verificado -> Em busca -> Verificado. */
@ExtendWith(MockitoExtension.class)
class SetorBuscaRegrasTest {

    @Mock private SetorBuscaRepository setorRepository;
    @Mock private SetorBuscaEntityConverter converter;
    @Mock private OcorrenciaEmergenciaRepository ocorrenciaRepository;
    @Mock private EquipeResgateRepository equipeRepository;
    @Mock private SecurityUtil securityUtil;
    @InjectMocks private SetorBuscaService service;

    @Test
    void setorJaAtivadoNaoEhDuplicado() {
        OcorrenciaEmergencia ocorrencia = new OcorrenciaEmergencia();
        ocorrencia.setFlExclusao(Boolean.FALSE);
        when(securityUtil.podeAtuarNaBusca()).thenReturn(true);
        when(ocorrenciaRepository.findById(5L)).thenReturn(Optional.of(ocorrencia));
        when(setorRepository.buscarPorOcorrenciaLinhaColuna(5L, -1, -1))
                .thenReturn(Optional.of(setor(StatusSetorEnum.NAOV, null)));

        SetorBuscaService.ResultadoAtivacaoSetor resultado = service.ativarSetor(5L, -1, -1);

        assertThat(resultado.isCriado()).isFalse();
        verify(setorRepository, never()).save(any());
    }

    @Test
    void assumirSetorPassaParaEmBusca() {
        SetorBusca setor = setor(StatusSetorEnum.NAOV, null);
        EquipeResgate equipe = equipe(7L);
        when(securityUtil.podeAtuarNaBusca()).thenReturn(true);
        when(setorRepository.findById(1L)).thenReturn(Optional.of(setor));
        when(equipeRepository.findById(7L)).thenReturn(Optional.of(equipe));
        when(setorRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        service.assumirSetor(1L, 7L);

        assertThat(setor.getStatusSetor()).isEqualTo(StatusSetorEnum.BUSC);
        assertThat(setor.getEquipe()).isSameAs(equipe);
    }

    @Test
    void setorEmBuscaNaoPodeSerAssumidoPorOutraEquipe() {
        when(securityUtil.podeAtuarNaBusca()).thenReturn(true);
        when(setorRepository.findById(1L)).thenReturn(Optional.of(setor(StatusSetorEnum.BUSC, equipe(7L))));
        when(equipeRepository.findById(8L)).thenReturn(Optional.of(equipe(8L)));

        assertThatThrownBy(() -> service.assumirSetor(1L, 8L)).isInstanceOf(RegraNegocioException.class);
    }

    @Test
    void setorNaoPulaDeNaoVerificadoParaVerificado() {
        when(securityUtil.podeAtuarNaBusca()).thenReturn(true);
        when(setorRepository.findById(1L)).thenReturn(Optional.of(setor(StatusSetorEnum.NAOV, null)));

        assertThatThrownBy(() -> service.atualizarStatusSetor(1L, "VERI")).isInstanceOf(RegraNegocioException.class);
        verify(setorRepository, never()).save(any());
    }

    @Test
    void semPerfilDeResgateNaoAtivaSetor() {
        when(securityUtil.podeAtuarNaBusca()).thenReturn(false);

        assertThatThrownBy(() -> service.ativarSetor(5L, 0, 0)).isInstanceOf(NaoAutorizadoException.class);
    }

    private SetorBusca setor(StatusSetorEnum status, EquipeResgate equipe) {
        SetorBusca s = new SetorBusca();
        s.setId(1L);
        s.setStatusSetor(status);
        s.setEquipe(equipe);
        s.setFlExclusao(Boolean.FALSE);
        return s;
    }

    private EquipeResgate equipe(Long id) {
        EquipeResgate e = new EquipeResgate();
        e.setId(id);
        e.setFlExclusao(Boolean.FALSE);
        return e;
    }
}
