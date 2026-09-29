package com.saferoute.api.dto;

import java.util.List;

public class EquipeResgateDTO {

    private Long idEquipe;
    private Long idUsuarioLider;
    private String nomeUsuarioLider;
    private String identificacaoEquipe;
    private List<UsuarioDTO> membros;

    public EquipeResgateDTO() {
    }

    public EquipeResgateDTO(Long idEquipe, Long idUsuarioLider, String nomeUsuarioLider, String identificacaoEquipe) {
        this.idEquipe = idEquipe;
        this.idUsuarioLider = idUsuarioLider;
        this.nomeUsuarioLider = nomeUsuarioLider;
        this.identificacaoEquipe = identificacaoEquipe;
    }

    public Long getIdEquipe() {
        return idEquipe;
    }

    public void setIdEquipe(Long idEquipe) {
        this.idEquipe = idEquipe;
    }

    public Long getIdUsuarioLider() {
        return idUsuarioLider;
    }

    public void setIdUsuarioLider(Long idUsuarioLider) {
        this.idUsuarioLider = idUsuarioLider;
    }

    public String getNomeUsuarioLider() {
        return nomeUsuarioLider;
    }

    public void setNomeUsuarioLider(String nomeUsuarioLider) {
        this.nomeUsuarioLider = nomeUsuarioLider;
    }

    public String getIdentificacaoEquipe() {
        return identificacaoEquipe;
    }

    public void setIdentificacaoEquipe(String identificacaoEquipe) {
        this.identificacaoEquipe = identificacaoEquipe;
    }

    public List<UsuarioDTO> getMembros() {
        return membros;
    }

    public void setMembros(List<UsuarioDTO> membros) {
        this.membros = membros;
    }
}
