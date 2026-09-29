package com.saferoute.api.enums;

public enum StatusAtividadeEnum {
    PREP("Previamente Preparada"),
    INCD("Iniciada"),
    FINA("Finalizada");

    private final String descricao;

    StatusAtividadeEnum(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
