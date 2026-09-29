package com.saferoute.api.dto;

import jakarta.validation.constraints.NotBlank;

public class AtualizarStatusOcorrenciaDTO {

    @NotBlank(message = "O novo status da ocorrência é obrigatório")
    private String novoStatus;

    private String observacoes;

    public AtualizarStatusOcorrenciaDTO() {
    }

    public AtualizarStatusOcorrenciaDTO(String novoStatus, String observacoes) {
        this.novoStatus = novoStatus;
        this.observacoes = observacoes;
    }

    public String getNovoStatus() {
        return novoStatus;
    }

    public void setNovoStatus(String novoStatus) {
        this.novoStatus = novoStatus;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}
