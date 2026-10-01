package com.saferoute.api.model;

import com.saferoute.api.enums.StatusSetorEnum;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
@Entity
@Table(
    name = "sfrSetorBusca",
    uniqueConstraints = @UniqueConstraint(
        name = "ukSetorOcorrenciaCelula",
        columnNames = {"idOcorrencia", "linha", "coluna"}
    )
)
@AttributeOverride(name = "id", column = @Column(name = "idSetor"))
public class SetorBusca extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idOcorrencia", nullable = false)
    private OcorrenciaEmergencia ocorrencia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idEquipe")
    private EquipeResgate equipe;

    @Column(name = "linha", nullable = false)
    private Integer linha;

    @Column(name = "coluna", nullable = false)
    private Integer coluna;

    @Enumerated(EnumType.STRING)
    @Column(name = "statusSetor", nullable = false, length = 4)
    private StatusSetorEnum statusSetor = StatusSetorEnum.NAOV;

    public SetorBusca() {
    }

    public OcorrenciaEmergencia getOcorrencia() {
        return ocorrencia;
    }

    public void setOcorrencia(OcorrenciaEmergencia ocorrencia) {
        this.ocorrencia = ocorrencia;
    }

    public EquipeResgate getEquipe() {
        return equipe;
    }

    public void setEquipe(EquipeResgate equipe) {
        this.equipe = equipe;
    }

    public Integer getLinha() {
        return linha;
    }

    public void setLinha(Integer linha) {
        this.linha = linha;
    }

    public Integer getColuna() {
        return coluna;
    }

    public void setColuna(Integer coluna) {
        this.coluna = coluna;
    }

    public StatusSetorEnum getStatusSetor() {
        return statusSetor;
    }

    public void setStatusSetor(StatusSetorEnum statusSetor) {
        this.statusSetor = statusSetor;
    }
}
