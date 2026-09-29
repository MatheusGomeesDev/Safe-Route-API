package com.saferoute.api.enums;

public enum StatusOcorrenciaEnum {
    ABER("Aberta"),
    BUSC("Em Busca"),
    LOCA("Pessoa Localizada"),
    ENCE("Encerrada");

    private final String descricao;

    StatusOcorrenciaEnum(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
