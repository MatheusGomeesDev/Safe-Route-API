package com.saferoute.api.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class LocalizacaoLoteDTO {

    @NotNull(message = "O ID da atividade é obrigatório")
    private Long idAtividade;

    @NotEmpty(message = "A lista de localizações não pode ser vazia")
    private List<LocalizacaoGpsDTO> pontos;

    public LocalizacaoLoteDTO() {
    }

    public LocalizacaoLoteDTO(Long idAtividade, List<LocalizacaoGpsDTO> pontos) {
        this.idAtividade = idAtividade;
        this.pontos = pontos;
    }

    public Long getIdAtividade() {
        return idAtividade;
    }

    public void setIdAtividade(Long idAtividade) {
        this.idAtividade = idAtividade;
    }

    public List<LocalizacaoGpsDTO> getPontos() {
        return pontos;
    }

    public void setPontos(List<LocalizacaoGpsDTO> pontos) {
        this.pontos = pontos;
    }
}
