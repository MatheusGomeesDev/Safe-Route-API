package com.saferoute.api.dto;

public class TempoMedioTrilhaDTO {

    private String trilhaRegiao;
    private Boolean dadosSuficientes;
    private Long tempoMedioMinutos;
    private String tempoMedioFormatado;
    private Long quantidadeAtividadesConcluidas;

    public TempoMedioTrilhaDTO() {
    }

    public TempoMedioTrilhaDTO(String trilhaRegiao, Boolean dadosSuficientes, Long tempoMedioMinutos, String tempoMedioFormatado, Long quantidadeAtividadesConcluidas) {
        this.trilhaRegiao = trilhaRegiao;
        this.dadosSuficientes = dadosSuficientes;
        this.tempoMedioMinutos = tempoMedioMinutos;
        this.tempoMedioFormatado = tempoMedioFormatado;
        this.quantidadeAtividadesConcluidas = quantidadeAtividadesConcluidas;
    }

    public String getTrilhaRegiao() {
        return trilhaRegiao;
    }

    public void setTrilhaRegiao(String trilhaRegiao) {
        this.trilhaRegiao = trilhaRegiao;
    }

    public Boolean getDadosSuficientes() {
        return dadosSuficientes;
    }

    public void setDadosSuficientes(Boolean dadosSuficientes) {
        this.dadosSuficientes = dadosSuficientes;
    }

    public Long getTempoMedioMinutos() {
        return tempoMedioMinutos;
    }

    public void setTempoMedioMinutos(Long tempoMedioMinutos) {
        this.tempoMedioMinutos = tempoMedioMinutos;
    }

    public String getTempoMedioFormatado() {
        return tempoMedioFormatado;
    }

    public void setTempoMedioFormatado(String tempoMedioFormatado) {
        this.tempoMedioFormatado = tempoMedioFormatado;
    }

    public Long getQuantidadeAtividadesConcluidas() {
        return quantidadeAtividadesConcluidas;
    }

    public void setQuantidadeAtividadesConcluidas(Long quantidadeAtividadesConcluidas) {
        this.quantidadeAtividadesConcluidas = quantidadeAtividadesConcluidas;
    }
}
