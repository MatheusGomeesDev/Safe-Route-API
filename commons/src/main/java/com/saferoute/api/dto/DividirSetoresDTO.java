package com.saferoute.api.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class DividirSetoresDTO {

    @NotNull(message = "O ID da ocorrência é obrigatório")
    private Long idOcorrencia;

    @NotEmpty(message = "Informe ao menos um código de bloco (ex: A1, A2, B1)")
    private List<String> codigosBlocos;

    public DividirSetoresDTO() {
    }

    public DividirSetoresDTO(Long idOcorrencia, List<String> codigosBlocos) {
        this.idOcorrencia = idOcorrencia;
        this.codigosBlocos = codigosBlocos;
    }

    public Long getIdOcorrencia() {
        return idOcorrencia;
    }

    public void setIdOcorrencia(Long idOcorrencia) {
        this.idOcorrencia = idOcorrencia;
    }

    public List<String> getCodigosBlocos() {
        return codigosBlocos;
    }

    public void setCodigosBlocos(List<String> codigosBlocos) {
        this.codigosBlocos = codigosBlocos;
    }
}
