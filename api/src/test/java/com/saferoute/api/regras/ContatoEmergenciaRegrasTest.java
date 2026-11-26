package com.saferoute.api.regras;

import com.saferoute.api.business.contato.ContatoEmergenciaEntityConverter;
import com.saferoute.api.business.contato.ContatoEmergenciaRepository;
import com.saferoute.api.business.contato.ContatoEmergenciaService;
import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.dto.ContatoEmergenciaDTO;
import com.saferoute.api.exception.RegraNegocioException;
import com.saferoute.api.model.ContatoEmergencia;
import com.saferoute.api.model.Usuario;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** Limite de três contatos de emergência e validação do telefone (Seção 4.4.4, UC03-E2). */
@ExtendWith(MockitoExtension.class)
class ContatoEmergenciaRegrasTest {

    @Mock private ContatoEmergenciaRepository repository;
    @Mock private ContatoEmergenciaEntityConverter converter;
    @Mock private SecurityUtil securityUtil;
    @InjectMocks private ContatoEmergenciaService service;

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setId(1L);
    }

    @Test
    void naoPermiteQuartoContato() {
        when(securityUtil.getUsuarioLogado()).thenReturn(usuario);
        when(repository.contarContatosAtivosPorUsuario(1L)).thenReturn(3L);

        assertThatThrownBy(() -> service.cadastrarContato(dto("41999998888")))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("limite");
        verify(repository, never()).save(any());
    }

    @Test
    void permiteTerceiroContato() {
        when(securityUtil.getUsuarioLogado()).thenReturn(usuario);
        when(repository.contarContatosAtivosPorUsuario(1L)).thenReturn(2L);
        when(converter.toEntity(any())).thenReturn(new ContatoEmergencia());
        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));

        service.cadastrarContato(dto("41999998888"));

        verify(repository).save(any());
    }

    @ParameterizedTest
    @ValueSource(strings = {"4133334444", "41999998888", "5541999998888"})
    void telefoneValidoPassa(String telefone) {
        assertThat(validator.validate(dto(telefone))).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"999998888", "(41) 99999-8888", "41 999998888", "abc4199999888", "55419999988887"})
    void telefoneInvalidoEhRejeitado(String telefone) {
        assertThat(validator.validate(dto(telefone)))
                .anyMatch(v -> v.getPropertyPath().toString().equals("telefoneContato"));
    }

    private ContatoEmergenciaDTO dto(String telefone) {
        return new ContatoEmergenciaDTO(null, null, "Maria", telefone);
    }
}
