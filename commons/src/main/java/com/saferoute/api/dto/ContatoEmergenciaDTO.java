package com.saferoute.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ContatoEmergenciaDTO {

    private Long idContato;
    private Long idUsuario;

    @NotBlank(message = "O nome do contato é obrigatório")
    @Size(max = 150, message = "O nome do contato não pode exceder 150 caracteres")
    private String nomeContato;

    @NotBlank(message = "O telefone de contato é obrigatório")
    // Somente dígitos, com DDD: 10 a 13 dígitos (fixo, celular e com código do país 55).
    @Pattern(regexp = "^\\d{10,13}$", message = "Telefone inválido: informe somente números, com DDD (10 a 13 dígitos)")
    @Size(max = 30, message = "O telefone de contato não pode exceder 30 caracteres")
    private String telefoneContato;

    public ContatoEmergenciaDTO() {
    }

    public ContatoEmergenciaDTO(Long idContato, Long idUsuario, String nomeContato, String telefoneContato) {
        this.idContato = idContato;
        this.idUsuario = idUsuario;
        this.nomeContato = nomeContato;
        this.telefoneContato = telefoneContato;
    }

    public Long getIdContato() {
        return idContato;
    }

    public void setIdContato(Long idContato) {
        this.idContato = idContato;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNomeContato() {
        return nomeContato;
    }

    public void setNomeContato(String nomeContato) {
        this.nomeContato = nomeContato;
    }

    public String getTelefoneContato() {
        return telefoneContato;
    }

    public void setTelefoneContato(String telefoneContato) {
        this.telefoneContato = telefoneContato;
    }
}
