package com.saferoute.api.enums;

public enum StatusMembroEnum {
    PEND("Pendente"),
    APRO("Aprovado"),
    RECU("Recusado");

    private final String descricao;

    StatusMembroEnum(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
