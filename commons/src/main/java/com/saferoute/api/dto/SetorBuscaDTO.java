package com.saferoute.api.dto;

public class SetorBuscaDTO {

    private Long idSetor;
    private Long idOcorrencia;
    private Long idEquipe;
    private String identificacaoEquipe;
    private Integer linha;
    private Integer coluna;
    private String statusSetor;
    private String statusSetorDescricao;

    public SetorBuscaDTO() {
    }

    public SetorBuscaDTO(Long idSetor, Long idOcorrencia, Long idEquipe, String identificacaoEquipe, Integer linha, Integer coluna, String statusSetor, String statusSetorDescricao) {
        this.idSetor = idSetor;
        this.idOcorrencia = idOcorrencia;
        this.idEquipe = idEquipe;
        this.identificacaoEquipe = identificacaoEquipe;
        this.linha = linha;
        this.coluna = coluna;
        this.statusSetor = statusSetor;
        this.statusSetorDescricao = statusSetorDescricao;
    }

    public Long getIdSetor() {
        return idSetor;
    }

    public void setIdSetor(Long idSetor) {
        this.idSetor = idSetor;
    }

    public Long getIdOcorrencia() {
        return idOcorrencia;
    }

    public void setIdOcorrencia(Long idOcorrencia) {
        this.idOcorrencia = idOcorrencia;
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

    public String getStatusSetor() {
        return statusSetor;
    }

    public void setStatusSetor(String statusSetor) {
        this.statusSetor = statusSetor;
    }

    public String getStatusSetorDescricao() {
        return statusSetorDescricao;
    }

    public void setStatusSetorDescricao(String statusSetorDescricao) {
        this.statusSetorDescricao = statusSetorDescricao;
    }
}
