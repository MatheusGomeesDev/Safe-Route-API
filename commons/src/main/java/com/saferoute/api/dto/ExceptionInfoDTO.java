package com.saferoute.api.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ExceptionInfoDTO {

    private String mensagem;
    private Integer status;
    private String erro;
    private LocalDateTime timestamp = LocalDateTime.now();
    private List<String> detalhes;

    public ExceptionInfoDTO() {
    }

    public ExceptionInfoDTO(String mensagem, Integer status, String erro) {
        this.mensagem = mensagem;
        this.status = status;
        this.erro = erro;
        this.timestamp = LocalDateTime.now();
    }

    public ExceptionInfoDTO(String mensagem, Integer status, String erro, List<String> detalhes) {
        this.mensagem = mensagem;
        this.status = status;
        this.erro = erro;
        this.detalhes = detalhes;
        this.timestamp = LocalDateTime.now();
    }

    public ExceptionInfoDTO(String mensagem, Integer status, String erro, LocalDateTime timestamp, List<String> detalhes) {
        this.mensagem = mensagem;
        this.status = status;
        this.erro = erro;
        this.timestamp = timestamp;
        this.detalhes = detalhes;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getErro() {
        return erro;
    }

    public void setErro(String erro) {
        this.erro = erro;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public List<String> getDetalhes() {
        return detalhes;
    }

    public void setDetalhes(List<String> detalhes) {
        this.detalhes = detalhes;
    }
}
