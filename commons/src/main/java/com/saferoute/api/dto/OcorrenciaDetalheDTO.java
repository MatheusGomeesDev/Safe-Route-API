package com.saferoute.api.dto;

import java.time.LocalDateTime;
import java.util.List;

public class OcorrenciaDetalheDTO {

    private Long idOcorrencia;
    private String statusOcorrencia;
    private LocalDateTime dataHoraAcionamento;
    private Double latitudeEmergencia;
    private Double longitudeEmergencia;
    private String observacoes;

    private Long idVitima;
    private String nomeVitima;
    private String emailVitima;
    private String telefoneVitima;
    private String enderecoVitima; // RN03

    private List<ContatoEmergenciaDTO> contatosEmergencia;

    private AtividadeDTO atividade;

    private LocalizacaoGpsDTO ultimaLocalizacao;

    private List<SetorBuscaDTO> setores;

    public OcorrenciaDetalheDTO() {
    }

    public Long getIdOcorrencia() {
        return idOcorrencia;
    }

    public void setIdOcorrencia(Long idOcorrencia) {
        this.idOcorrencia = idOcorrencia;
    }

    public String getStatusOcorrencia() {
        return statusOcorrencia;
    }

    public void setStatusOcorrencia(String statusOcorrencia) {
        this.statusOcorrencia = statusOcorrencia;
    }

    public LocalDateTime getDataHoraAcionamento() {
        return dataHoraAcionamento;
    }

    public void setDataHoraAcionamento(LocalDateTime dataHoraAcionamento) {
        this.dataHoraAcionamento = dataHoraAcionamento;
    }

    public Double getLatitudeEmergencia() {
        return latitudeEmergencia;
    }

    public void setLatitudeEmergencia(Double latitudeEmergencia) {
        this.latitudeEmergencia = latitudeEmergencia;
    }

    public Double getLongitudeEmergencia() {
        return longitudeEmergencia;
    }

    public void setLongitudeEmergencia(Double longitudeEmergencia) {
        this.longitudeEmergencia = longitudeEmergencia;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Long getIdVitima() {
        return idVitima;
    }

    public void setIdVitima(Long idVitima) {
        this.idVitima = idVitima;
    }

    public String getNomeVitima() {
        return nomeVitima;
    }

    public void setNomeVitima(String nomeVitima) {
        this.nomeVitima = nomeVitima;
    }

    public String getEmailVitima() {
        return emailVitima;
    }

    public void setEmailVitima(String emailVitima) {
        this.emailVitima = emailVitima;
    }

    public String getTelefoneVitima() {
        return telefoneVitima;
    }

    public void setTelefoneVitima(String telefoneVitima) {
        this.telefoneVitima = telefoneVitima;
    }

    public String getEnderecoVitima() {
        return enderecoVitima;
    }

    public void setEnderecoVitima(String enderecoVitima) {
        this.enderecoVitima = enderecoVitima;
    }

    public List<ContatoEmergenciaDTO> getContatosEmergencia() {
        return contatosEmergencia;
    }

    public void setContatosEmergencia(List<ContatoEmergenciaDTO> contatosEmergencia) {
        this.contatosEmergencia = contatosEmergencia;
    }

    public AtividadeDTO getAtividade() {
        return atividade;
    }

    public void setAtividade(AtividadeDTO atividade) {
        this.atividade = atividade;
    }

    public LocalizacaoGpsDTO getUltimaLocalizacao() {
        return ultimaLocalizacao;
    }

    public void setUltimaLocalizacao(LocalizacaoGpsDTO ultimaLocalizacao) {
        this.ultimaLocalizacao = ultimaLocalizacao;
    }

    public List<SetorBuscaDTO> getSetores() {
        return setores;
    }

    public void setSetores(List<SetorBuscaDTO> setores) {
        this.setores = setores;
    }
}
