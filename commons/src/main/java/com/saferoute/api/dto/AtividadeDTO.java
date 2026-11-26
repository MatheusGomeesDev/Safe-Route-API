package com.saferoute.api.dto;

import java.time.LocalDateTime;

public class AtividadeDTO {

    private Long idAtividade;
    private Long idUsuario;
    private String nomeUsuario;
    private String trilhaRegiao;
    private LocalDateTime horarioInicio;
    private LocalDateTime previsaoRetorno;
    private LocalDateTime horarioFim;
    private Boolean possuiAcampamento;
    private Integer quantidadeParticipantes;
    private Boolean presencaMenores;
    private String idadesMenores;
    private String statusAtividade;
    private LocalDateTime dataCadastro;

    public AtividadeDTO() {
    }

    public Long getIdAtividade() {
        return idAtividade;
    }

    public void setIdAtividade(Long idAtividade) {
        this.idAtividade = idAtividade;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getTrilhaRegiao() {
        return trilhaRegiao;
    }

    public void setTrilhaRegiao(String trilhaRegiao) {
        this.trilhaRegiao = trilhaRegiao;
    }

    public LocalDateTime getHorarioInicio() {
        return horarioInicio;
    }

    public void setHorarioInicio(LocalDateTime horarioInicio) {
        this.horarioInicio = horarioInicio;
    }

    public LocalDateTime getPrevisaoRetorno() {
        return previsaoRetorno;
    }

    public void setPrevisaoRetorno(LocalDateTime previsaoRetorno) {
        this.previsaoRetorno = previsaoRetorno;
    }

    public LocalDateTime getHorarioFim() {
        return horarioFim;
    }

    public void setHorarioFim(LocalDateTime horarioFim) {
        this.horarioFim = horarioFim;
    }

    public Boolean getPossuiAcampamento() {
        return possuiAcampamento;
    }

    public void setPossuiAcampamento(Boolean possuiAcampamento) {
        this.possuiAcampamento = possuiAcampamento;
    }

    public Integer getQuantidadeParticipantes() {
        return quantidadeParticipantes;
    }

    public void setQuantidadeParticipantes(Integer quantidadeParticipantes) {
        this.quantidadeParticipantes = quantidadeParticipantes;
    }

    public Boolean getPresencaMenores() {
        return presencaMenores;
    }

    public void setPresencaMenores(Boolean presencaMenores) {
        this.presencaMenores = presencaMenores;
    }

    public String getIdadesMenores() {
        return idadesMenores;
    }

    public void setIdadesMenores(String idadesMenores) {
        this.idadesMenores = idadesMenores;
    }

    public String getStatusAtividade() {
        return statusAtividade;
    }

    public void setStatusAtividade(String statusAtividade) {
        this.statusAtividade = statusAtividade;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}
