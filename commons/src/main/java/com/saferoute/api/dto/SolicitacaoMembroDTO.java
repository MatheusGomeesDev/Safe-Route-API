package com.saferoute.api.dto;

import java.time.LocalDateTime;

public class SolicitacaoMembroDTO {

    private Long idMembro;
    private Long idEquipe;
    private String identificacaoEquipe;
    private Long idUsuario;
    private String nomeUsuario;
    private String statusMembro;
    private LocalDateTime dataCadastro;

    public SolicitacaoMembroDTO() {
    }

    public Long getIdMembro() {
        return idMembro;
    }

    public void setIdMembro(Long idMembro) {
        this.idMembro = idMembro;
    }

    public Long getIdEquipe() {
        return idEquipe;
    }

    public void setIdEquipe(Long idEquipe) {
        this.idEquipe = idEquipe;
    }

    public String getIdentificacaoEquipe() {
        return identificacaoEquipe;
    }

    public void setIdentificacaoEquipe(String identificacaoEquipe) {
        this.identificacaoEquipe = identificacaoEquipe;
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

    public String getStatusMembro() {
        return statusMembro;
    }

    public void setStatusMembro(String statusMembro) {
        this.statusMembro = statusMembro;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}
