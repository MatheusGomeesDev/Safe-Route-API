package com.saferoute.api.model;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table(name = "sfrEquipeResgate")
@AttributeOverride(name = "id", column = @Column(name = "idEquipe"))
public class EquipeResgate extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuarioLider")
    private Usuario usuarioLider;

    @Column(name = "identificacaoEquipe", nullable = false, length = 100)
    private String identificacaoEquipe;

    public EquipeResgate() {
    }

    public Usuario getUsuarioLider() {
        return usuarioLider;
    }

    public void setUsuarioLider(Usuario usuarioLider) {
        this.usuarioLider = usuarioLider;
    }

    public String getIdentificacaoEquipe() {
        return identificacaoEquipe;
    }

    public void setIdentificacaoEquipe(String identificacaoEquipe) {
        this.identificacaoEquipe = identificacaoEquipe;
    }
}
