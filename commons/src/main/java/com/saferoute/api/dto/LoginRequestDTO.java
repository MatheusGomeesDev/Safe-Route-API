package com.saferoute.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginRequestDTO {

    @NotBlank(message = "O e-mail de login é obrigatório")
    @Email(message = "E-mail inválido")
    private String emailLogin;

    @NotBlank(message = "A senha é obrigatória")
    @Size(min = 6, message = "A senha deve conter no mínimo 6 caracteres")
    private String senha;

    public LoginRequestDTO() {
    }

    public LoginRequestDTO(String emailLogin, String senha) {
        this.emailLogin = emailLogin;
        this.senha = senha;
    }

    public String getEmailLogin() {
        return emailLogin;
    }

    public void setEmailLogin(String emailLogin) {
        this.emailLogin = emailLogin;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
