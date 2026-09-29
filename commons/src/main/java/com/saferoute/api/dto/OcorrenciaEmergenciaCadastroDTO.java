package com.saferoute.api.dto;

import jakarta.validation.constraints.NotNull;

public class OcorrenciaEmergenciaCadastroDTO {

    @NotNull(message = "O identificador da atividade é obrigatório")
    private Long idAtividade;

    @NotNull(message = "A latitude é obrigatória para o envio da emergência")
    private Double latitudeEmergencia;

    @NotNull(message = "A longitude é obrigatória para o envio da emergência")
    private Double longitudeEmergencia;

    private String observacoes;

    public OcorrenciaEmergenciaCadastroDTO() {
    }

    public Long getIdAtividade() {
        return idAtividade;
    }

    public void setIdAtividade(Long idAtividade) {
        this.idAtividade = idAtividade;
    }

    public Double getLatitudeEmergencia() {
        return latitudeEmergencia;
    }

    public void setLatitudeEmergencia(Double latitudeEmergencia) {
        this.latitudeEmergencia = latitudeEmergencia;
    }

    public Double getLongitudeEmergencia() {
        return longitudeEmergencia;
    }

    public void setLongitudeEmergencia(Double longitudeEmergencia) {
        this.longitudeEmergencia = longitudeEmergencia;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}
