package com.saferoute.api.model;

import com.saferoute.api.enums.StatusOcorrenciaEnum;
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
@Table(name = "sfrOcorrenciaEmergencia")
@AttributeOverride(name = "id", column = @Column(name = "idOcorrencia"))
public class OcorrenciaEmergencia extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idAtividade", nullable = false)
    private Atividade atividade;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuarioResponsavel")
    private Usuario usuarioResponsavel;

    @Column(name = "dataHoraAcionamento", nullable = false)
    private LocalDateTime dataHoraAcionamento = LocalDateTime.now();

    @Column(name = "latitudeEmergencia", nullable = false)
    private Double latitudeEmergencia;

    @Column(name = "longitudeEmergencia", nullable = false)
    private Double longitudeEmergencia;

    @Enumerated(EnumType.STRING)
    @Column(name = "statusOcorrencia", nullable = false, length = 4)
    private StatusOcorrenciaEnum statusOcorrencia = StatusOcorrenciaEnum.ABER;

    @Column(name = "observacoes", columnDefinition = "TEXT")
    private String observacoes;

    public OcorrenciaEmergencia() {
    }

    public Atividade getAtividade() {
        return atividade;
    }

    public void setAtividade(Atividade atividade) {
        this.atividade = atividade;
    }

    public Usuario getUsuarioResponsavel() {
        return usuarioResponsavel;
    }

    public void setUsuarioResponsavel(Usuario usuarioResponsavel) {
        this.usuarioResponsavel = usuarioResponsavel;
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

    public StatusOcorrenciaEnum getStatusOcorrencia() {
        return statusOcorrencia;
    }

    public void setStatusOcorrencia(StatusOcorrenciaEnum statusOcorrencia) {
        this.statusOcorrencia = statusOcorrencia;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}
