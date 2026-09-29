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
@Entity
@Table(name = "sfrSetorBusca")
@AttributeOverride(name = "id", column = @Column(name = "idSetor"))
public class SetorBusca extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idOcorrencia", nullable = false)
    private OcorrenciaEmergencia ocorrencia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idEquipe")
    private EquipeResgate equipe;

    @Column(name = "codigoBloco", nullable = false, length = 20)
    private String codigoBloco; // Ex: A1, A2, B1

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

    public String getCodigoBloco() {
        return codigoBloco;
    }

    public void setCodigoBloco(String codigoBloco) {
        this.codigoBloco = codigoBloco;
    }

    public StatusSetorEnum getStatusSetor() {
        return statusSetor;
    }

    public void setStatusSetor(StatusSetorEnum statusSetor) {
        this.statusSetor = statusSetor;
    }
}
