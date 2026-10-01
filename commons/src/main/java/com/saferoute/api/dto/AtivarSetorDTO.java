package com.saferoute.api.dto;

import jakarta.validation.constraints.NotNull;

public class AtivarSetorDTO {

    private Long idOcorrencia;

    @NotNull(message = "Informe a linha da célula do grid.")
    private Integer linha;

    @NotNull(message = "Informe a coluna da célula do grid.")
    private Integer coluna;

    public AtivarSetorDTO() {
    }

    public AtivarSetorDTO(Long idOcorrencia, Integer linha, Integer coluna) {
        this.idOcorrencia = idOcorrencia;
        this.linha = linha;
        this.coluna = coluna;
    }

    public Long getIdOcorrencia() {
        return idOcorrencia;
    }

    public void setIdOcorrencia(Long idOcorrencia) {
        this.idOcorrencia = idOcorrencia;
    }

    public Integer getLinha() {
        return linha;
    }

    public void setLinha(Integer linha) {
        this.linha = linha;
    }

    public Integer getColuna() {
        return coluna;
    }

    public void setColuna(Integer coluna) {
        this.coluna = coluna;
    }
}
