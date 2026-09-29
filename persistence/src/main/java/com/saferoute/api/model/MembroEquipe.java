package com.saferoute.api.model;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table(name = "sfrMembroEquipe")
@AttributeOverride(name = "id", column = @Column(name = "idMembro"))
public class MembroEquipe extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idEquipe", nullable = false)
    private EquipeResgate equipe;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;

    public MembroEquipe() {
    }

    public EquipeResgate getEquipe() {
        return equipe;
    }

    public void setEquipe(EquipeResgate equipe) {
        this.equipe = equipe;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
