package com.saferoute.api.model;

import com.saferoute.api.enums.TipoPerfilEnum;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
@Entity
@Table(name = "sfrPerfil")
@AttributeOverride(name = "id", column = @Column(name = "idPerfil"))
public class Perfil extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "nomePerfil", nullable = false, unique = true, length = 10)
    private TipoPerfilEnum nomePerfil;

    @Column(name = "descricao", length = 255)
    private String descricao;

    public Perfil() {
    }

    public TipoPerfilEnum getNomePerfil() {
        return nomePerfil;
    }

    public void setNomePerfil(TipoPerfilEnum nomePerfil) {
        this.nomePerfil = nomePerfil;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
