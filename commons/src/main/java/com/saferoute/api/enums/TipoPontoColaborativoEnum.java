package com.saferoute.api.enums;

public enum TipoPontoColaborativoEnum {
    AGUA("Fonte de Água"),
    CACH("Cachoeira"),
    ABRG("Abrigo"),
    PERG("Perigo"),
    DESM("Desmoronamento"),
    BLOQ("Passagem Bloqueada"),
    ALTC("Alteração do Caminho");

    private final String descricao;

    TipoPontoColaborativoEnum(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
