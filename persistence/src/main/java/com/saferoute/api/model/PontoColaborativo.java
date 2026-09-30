package com.saferoute.api.model;

import com.saferoute.api.enums.TipoPontoColaborativoEnum;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "sfrPontoColaborativo")
@AttributeOverride(name = "id", column = @Column(name = "idPonto"))
public class PontoColaborativo extends BaseEntity {

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipoPonto", nullable = false, length = 4)
    private TipoPontoColaborativoEnum tipoPonto;

    @Column(name = "descricao", length = 255)
    private String descricao;

    @Column(name = "latitude", nullable = false)
    private Double latitude;

    @Column(name = "longitude", nullable = false)
    private Double longitude;

    @Column(name = "dataRegistro", nullable = false)
    private LocalDateTime dataRegistro = LocalDateTime.now();

    @Column(name = "statusAtivo", nullable = false)
    private Boolean statusAtivo = Boolean.TRUE;

    public PontoColaborativo() {
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public TipoPontoColaborativoEnum getTipoPonto() {
        return tipoPonto;
    }

    public void setTipoPonto(TipoPontoColaborativoEnum tipoPonto) {
        this.tipoPonto = tipoPonto;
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
