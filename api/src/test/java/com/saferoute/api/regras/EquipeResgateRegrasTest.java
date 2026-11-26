package com.saferoute.api.regras;

import com.saferoute.api.business.resgate.EquipeResgateEntityConverter;
import com.saferoute.api.business.resgate.EquipeResgateRepository;
import com.saferoute.api.business.resgate.EquipeResgateService;
import com.saferoute.api.business.resgate.MembroEquipeRepository;
import com.saferoute.api.dto.EquipeResgateDTO;
import com.saferoute.api.dto.UsuarioDTO;
import com.saferoute.api.enums.StatusMembroEnum;
import com.saferoute.api.enums.TipoPerfilEnum;
import com.saferoute.api.model.EquipeResgate;
import com.saferoute.api.model.MembroEquipe;
import com.saferoute.api.model.Perfil;
import com.saferoute.api.model.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/** A lista pública de equipes não expõe dados pessoais dos membros (RN03 / LGPD). */
@ExtendWith(MockitoExtension.class)
class EquipeResgateRegrasTest {

    @Mock private EquipeResgateRepository equipeRepository;
    @Mock private MembroEquipeRepository membroRepository;
    @Mock private EquipeResgateEntityConverter converter;
    @InjectMocks private EquipeResgateService service;

    @Test
    void listaDeEquipesNaoExpoeEnderecoNemEmailDosMembros() {
        EquipeResgate equipe = new EquipeResgate();
        equipe.setId(1L);
        equipe.setIdentificacaoEquipe("Equipe Alfa");

        Perfil resg = new Perfil();
        resg.setNomePerfil(TipoPerfilEnum.RESG);
        Usuario membro = new Usuario();
        membro.setId(202L);
        membro.setNome("Diego Martins");
        membro.setEmailLogin("diego@exemplo.test");
        membro.setEndereco("Rua Exemplo, 66");
        membro.setCidade("Morretes");
        membro.setDataNascimento(LocalDate.of(1991, 2, 11));
        membro.setPerfil(resg);
        MembroEquipe vinculo = new MembroEquipe();
        vinculo.setEquipe(equipe);
        vinculo.setUsuario(membro);
        vinculo.setStatusMembro(StatusMembroEnum.APRO);

        when(equipeRepository.listarEquipesAtivas()).thenReturn(List.of(equipe));
        when(converter.toDTO(any())).thenReturn(new EquipeResgateDTO());
        when(membroRepository.findByEquipeIdAndStatusMembroAndFlExclusaoFalse(1L, StatusMembroEnum.APRO))
                .thenReturn(List.of(vinculo));

        UsuarioDTO exposto = service.listarEquipesAtivas().get(0).getMembros().get(0);

        assertThat(exposto.getIdUsuario()).isEqualTo(202L);
        assertThat(exposto.getNome()).isEqualTo("Diego Martins");
        assertThat(exposto.getNomePerfil()).isEqualTo("RESG");
        assertThat(exposto.getEndereco()).isNull();
        assertThat(exposto.getEmailLogin()).isNull();
        assertThat(exposto.getCidade()).isNull();
        assertThat(exposto.getDataNascimento()).isNull();
    }
}
