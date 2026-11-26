package com.saferoute.api.model;

import com.saferoute.api.enums.StatusAtividadeEnum;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "sfrAtividade")
@AttributeOverride(name = "id", column = @Column(name = "idAtividade"))
public class Atividade extends BaseEntity {

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;

    @Column(name = "trilhaRegiao", nullable = false, length = 200)
    private String trilhaRegiao;

    @Column(name = "horarioInicio", nullable = false)
    private LocalDateTime horarioInicio;

    @Column(name = "previsaoRetorno", nullable = false)
    private LocalDateTime previsaoRetorno;

    @Column(name = "horarioFim")
    private LocalDateTime horarioFim;

    @Column(name = "possuiAcampamento", nullable = false)
    private Boolean possuiAcampamento = Boolean.FALSE;

    @Column(name = "quantidadeParticipantes", nullable = false)
    private Integer quantidadeParticipantes = 1;

    @Column(name = "presencaMenores", nullable = false)
    private Boolean presencaMenores = Boolean.FALSE;

    @Column(name = "idadesMenores", length = 100)
    private String idadesMenores;

    @Enumerated(EnumType.STRING)
    @Column(name = "statusAtividade", nullable = false, length = 4)
    private StatusAtividadeEnum statusAtividade = StatusAtividadeEnum.PREP;

    public Atividade() {
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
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

    public StatusAtividadeEnum getStatusAtividade() {
        return statusAtividade;
    }

    public void setStatusAtividade(StatusAtividadeEnum statusAtividade) {
        this.statusAtividade = statusAtividade;
    }
}
