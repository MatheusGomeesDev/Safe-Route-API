package com.saferoute.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class AtividadeCadastroDTO {

    @NotBlank(message = "A trilha ou região é obrigatória")
    @Size(max = 200, message = "A trilha ou região não pode exceder 200 caracteres")
    private String trilhaRegiao;

    @NotNull(message = "O horário de início é obrigatório")
    private LocalDateTime horarioInicio;

    @NotNull(message = "A previsão de retorno é obrigatória")
    private LocalDateTime previsaoRetorno;

    private Boolean possuiAcampamento = Boolean.FALSE;
    private Integer quantidadeParticipantes = 1;
    private Boolean presencaMenores = Boolean.FALSE;
    private String idadesMenores;

    public AtividadeCadastroDTO() {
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
}
