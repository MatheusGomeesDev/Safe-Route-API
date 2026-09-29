package com.saferoute.api.dto;

public class LoginResponseDTO {

    private String token;
    private String tipoToken = "Bearer";
    private Long idUsuario;
    private String nome;
    private String emailLogin;
    private String perfil;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(String token, Long idUsuario, String nome, String emailLogin, String perfil) {
        this.token = token;
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.emailLogin = emailLogin;
        this.perfil = perfil;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTipoToken() {
        return tipoToken;
    }

    public void setTipoToken(String tipoToken) {
        this.tipoToken = tipoToken;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmailLogin() {
        return emailLogin;
    }

    public void setEmailLogin(String emailLogin) {
        this.emailLogin = emailLogin;
    }

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }
}
