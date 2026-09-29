package com.saferoute.api.dto;

import java.time.LocalDateTime;

public class OcorrenciaEmergenciaDTO {

    private Long idOcorrencia;
    private Long idAtividade;
    private String trilhaRegiao;
    private Long idUsuarioVitima;
    private String nomeVitima;
    private Long idUsuarioResponsavel;
    private String nomeUsuarioResponsavel;
    private LocalDateTime dataHoraAcionamento;
    private Double latitudeEmergencia;
    private Double longitudeEmergencia;
    private String statusOcorrencia;
    private String observacoes;

    public OcorrenciaEmergenciaDTO() {
    }

    public Long getIdOcorrencia() {
        return idOcorrencia;
    }

    public void setIdOcorrencia(Long idOcorrencia) {
        this.idOcorrencia = idOcorrencia;
    }

    public Long getIdAtividade() {
        return idAtividade;
    }

    public void setIdAtividade(Long idAtividade) {
        this.idAtividade = idAtividade;
    }

    public String getTrilhaRegiao() {
        return trilhaRegiao;
    }

    public void setTrilhaRegiao(String trilhaRegiao) {
        this.trilhaRegiao = trilhaRegiao;
    }

    public Long getIdUsuarioVitima() {
        return idUsuarioVitima;
    }

    public void setIdUsuarioVitima(Long idUsuarioVitima) {
        this.idUsuarioVitima = idUsuarioVitima;
    }

    public String getNomeVitima() {
        return nomeVitima;
    }

    public void setNomeVitima(String nomeVitima) {
        this.nomeVitima = nomeVitima;
    }

    public Long getIdUsuarioResponsavel() {
        return idUsuarioResponsavel;
    }

    public void setIdUsuarioResponsavel(Long idUsuarioResponsavel) {
        this.idUsuarioResponsavel = idUsuarioResponsavel;
    }

    public String getNomeUsuarioResponsavel() {
        return nomeUsuarioResponsavel;
    }

    public void setNomeUsuarioResponsavel(String nomeUsuarioResponsavel) {
        this.nomeUsuarioResponsavel = nomeUsuarioResponsavel;
    }

    public LocalDateTime getDataHoraAcionamento() {
        return dataHoraAcionamento;
    }

    public void setDataHoraAcionamento(LocalDateTime dataHoraAcionamento) {
        this.dataHoraAcionamento = dataHoraAcionamento;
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

    public String getStatusOcorrencia() {
        return statusOcorrencia;
    }

    public void setStatusOcorrencia(String statusOcorrencia) {
        this.statusOcorrencia = statusOcorrencia;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}
