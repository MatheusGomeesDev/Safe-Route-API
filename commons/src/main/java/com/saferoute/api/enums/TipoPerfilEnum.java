package com.saferoute.api.enums;

public enum TipoPerfilEnum {
    TRIL("Trilheiro"),
    RESG("Equipe de Resgate"),
    ADMN("Administrador");

    private final String descricao;

    TipoPerfilEnum(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
