package com.saferoute.api.enums;

public enum StatusSetorEnum {
    NAOV("Não Verificado"),
    BUSC("Em Busca"),
    VERI("Verificado");

    private final String descricao;

    StatusSetorEnum(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
