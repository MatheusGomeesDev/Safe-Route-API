package com.saferoute.api.config;

import com.saferoute.api.dto.ExceptionInfoDTO;
import com.saferoute.api.exception.NaoAutorizadoException;
import com.saferoute.api.exception.RecursoNaoEncontradoException;
import com.saferoute.api.exception.RegraNegocioException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ExceptionInfoDTO> tratarRecursoNaoEncontrado(RecursoNaoEncontradoException ex) {
        ExceptionInfoDTO erro = new ExceptionInfoDTO(ex.getMessage(), HttpStatus.NOT_FOUND.value(), "Recurso Não Encontrado");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<ExceptionInfoDTO> tratarRegraNegocio(RegraNegocioException ex) {
        ExceptionInfoDTO erro = new ExceptionInfoDTO(ex.getMessage(), HttpStatus.BAD_REQUEST.value(), "Regra de Negócio Violada");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    @ExceptionHandler(NaoAutorizadoException.class)
    public ResponseEntity<ExceptionInfoDTO> tratarNaoAutorizado(NaoAutorizadoException ex) {
        ExceptionInfoDTO erro = new ExceptionInfoDTO(ex.getMessage(), HttpStatus.FORBIDDEN.value(), "Acesso Negado");
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(erro);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ExceptionInfoDTO> tratarAccessDenied(AccessDeniedException ex) {
        ExceptionInfoDTO erro = new ExceptionInfoDTO("Acesso negado para o recurso solicitado", HttpStatus.FORBIDDEN.value(), "Proibido");
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(erro);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ExceptionInfoDTO> tratarCredenciaisInvalidas(BadCredentialsException ex) {
        ExceptionInfoDTO erro = new ExceptionInfoDTO("Credenciais de login inválidas", HttpStatus.UNAUTHORIZED.value(), "Não Autorizado");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionInfoDTO> tratarValidacoes(MethodArgumentNotValidException ex) {
        List<String> detalhes = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.toList());
        ExceptionInfoDTO erro = new ExceptionInfoDTO("Erro de validação dos dados", HttpStatus.BAD_REQUEST.value(), "Dados Inválidos", detalhes);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionInfoDTO> tratarErroInesperado(Exception ex) {
        ExceptionInfoDTO erro = new ExceptionInfoDTO(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value(), "Erro Interno do Servidor");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }
}
