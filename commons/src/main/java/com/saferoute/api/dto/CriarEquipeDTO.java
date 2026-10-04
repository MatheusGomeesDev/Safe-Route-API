package com.saferoute.api.dto;

import jakarta.validation.constraints.NotBlank;

public class CriarEquipeDTO {

    @NotBlank(message = "Informe a identificação da equipe/grupo.")
    private String identificacaoEquipe;

    public CriarEquipeDTO() {
    }

    public String getIdentificacaoEquipe() {
        return identificacaoEquipe;
    }

    public void setIdentificacaoEquipe(String identificacaoEquipe) {
        this.identificacaoEquipe = identificacaoEquipe;
    }
}
