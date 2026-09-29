package com.saferoute.api.dto;

import java.time.LocalDateTime;

public class PontoColaborativoDTO {

    private Long idPonto;
    private Long idUsuario;
    private String nomeUsuario;
    private String tipoPonto;
    private String tipoPontoDescricao;
    private String descricao;
    private Double latitude;
    private Double longitude;
    private LocalDateTime dataRegistro;
    private Boolean statusAtivo;

    public PontoColaborativoDTO() {
    }

    public Long getIdPonto() {
        return idPonto;
    }

    public void setIdPonto(Long idPonto) {
        this.idPonto = idPonto;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getTipoPonto() {
        return tipoPonto;
    }

    public void setTipoPonto(String tipoPonto) {
        this.tipoPonto = tipoPonto;
    }

    public String getTipoPontoDescricao() {
        return tipoPontoDescricao;
    }

    public void setTipoPontoDescricao(String tipoPontoDescricao) {
        this.tipoPontoDescricao = tipoPontoDescricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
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

    public LocalDateTime getDataRegistro() {
        return dataRegistro;
    }

    public void setDataRegistro(LocalDateTime dataRegistro) {
        this.dataRegistro = dataRegistro;
    }

    public Boolean getStatusAtivo() {
        return statusAtivo;
    }

    public void setStatusAtivo(Boolean statusAtivo) {
        this.statusAtivo = statusAtivo;
    }
}
