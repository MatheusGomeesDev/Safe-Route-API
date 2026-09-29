package com.saferoute.api.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class LocalizacaoGpsDTO {

    private Long idLocalizacao;
    private Long idAtividade;

    @NotNull(message = "A latitude é obrigatória")
    private Double latitude;

    @NotNull(message = "A longitude é obrigatória")
    private Double longitude;

    private LocalDateTime dataHoraRegistro = LocalDateTime.now();
    private Boolean sincronizado = Boolean.TRUE;

    public LocalizacaoGpsDTO() {
    }

    public LocalizacaoGpsDTO(Long idLocalizacao, Long idAtividade, Double latitude, Double longitude, LocalDateTime dataHoraRegistro, Boolean sincronizado) {
        this.idLocalizacao = idLocalizacao;
        this.idAtividade = idAtividade;
        this.latitude = latitude;
        this.longitude = longitude;
        this.dataHoraRegistro = dataHoraRegistro;
        this.sincronizado = sincronizado;
    }

    public Long getIdLocalizacao() {
        return idLocalizacao;
    }

    public void setIdLocalizacao(Long idLocalizacao) {
        this.idLocalizacao = idLocalizacao;
    }

    public Long getIdAtividade() {
        return idAtividade;
    }

    public void setIdAtividade(Long idAtividade) {
        this.idAtividade = idAtividade;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public LocalDateTime getDataHoraRegistro() {
        return dataHoraRegistro;
    }

    public void setDataHoraRegistro(LocalDateTime dataHoraRegistro) {
        this.dataHoraRegistro = dataHoraRegistro;
    }

    public Boolean getSincronizado() {
        return sincronizado;
    }

    public void setSincronizado(Boolean sincronizado) {
        this.sincronizado = sincronizado;
    }
}
