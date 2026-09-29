package com.saferoute.api.business.localizacao;

import com.saferoute.api.business.atividade.AtividadeService;
import com.saferoute.api.config.security.SecurityUtil;
import com.saferoute.api.dto.LocalizacaoGpsDTO;
import com.saferoute.api.dto.LocalizacaoLoteDTO;
import com.saferoute.api.exception.NaoAutorizadoException;
import com.saferoute.api.exception.RecursoNaoEncontradoException;
import com.saferoute.api.model.Atividade;
import com.saferoute.api.model.LocalizacaoGps;
import com.saferoute.api.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class LocalizacaoGpsService {

    @Autowired
    private LocalizacaoGpsRepository localizacaoGpsRepository;

    @Autowired
    private LocalizacaoGpsEntityConverter localizacaoGpsEntityConverter;

    @Autowired
    private AtividadeService atividadeService;

    @Autowired
    private SecurityUtil securityUtil;

    @Transactional
    public LocalizacaoGpsDTO registrarLocalizacao(LocalizacaoGpsDTO dto) {
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();
        Atividade atividade = atividadeService.buscarEntidadePorId(dto.getIdAtividade());

        if (!atividade.getUsuario().getId().equals(usuarioLogado.getId())) {
            throw new NaoAutorizadoException("Você não possui permissão para registrar coordenadas para esta atividade.");
        }

        LocalizacaoGps entity = localizacaoGpsEntityConverter.toEntity(dto);
        entity.setId(null);
        entity.setAtividade(atividade);
        if (entity.getDataHoraRegistro() == null) {
            entity.setDataHoraRegistro(LocalDateTime.now());
        }
        entity.setSincronizado(Boolean.TRUE);
        entity.setFlExclusao(Boolean.FALSE);

        entity = localizacaoGpsRepository.save(entity);
        return localizacaoGpsEntityConverter.toDTO(entity);
    }

    @Transactional
    public List<LocalizacaoGpsDTO> registrarLote(LocalizacaoLoteDTO loteDTO) {
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();
        Atividade atividade = atividadeService.buscarEntidadePorId(loteDTO.getIdAtividade());

        if (!atividade.getUsuario().getId().equals(usuarioLogado.getId())) {
            throw new NaoAutorizadoException("Você não possui permissão para sincronizar coordenadas para esta atividade.");
        }

        List<LocalizacaoGps> entities = new ArrayList<>();
        for (LocalizacaoGpsDTO ponto : loteDTO.getPontos()) {
            LocalizacaoGps entity = localizacaoGpsEntityConverter.toEntity(ponto);
            entity.setId(null);
            entity.setAtividade(atividade);
            if (entity.getDataHoraRegistro() == null) {
                entity.setDataHoraRegistro(LocalDateTime.now());
            }
            entity.setSincronizado(Boolean.TRUE);
            entity.setFlExclusao(Boolean.FALSE);
            entities.add(entity);
        }

        entities = localizacaoGpsRepository.saveAll(entities);
        return localizacaoGpsEntityConverter.toDTOList(entities);
    }

    public List<LocalizacaoGpsDTO> listarPorAtividade(Long idAtividade) {
        Atividade atividade = atividadeService.buscarEntidadePorId(idAtividade);
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();

        if (!atividade.getUsuario().getId().equals(usuarioLogado.getId())) {
            if (!securityUtil.isEquipeResgateOuAdmin()) {
                throw new NaoAutorizadoException("Sem permissão para consultar a rota desta atividade.");
            }
        }

        List<LocalizacaoGps> localizacoes = localizacaoGpsRepository.listarPorAtividade(idAtividade);
        return localizacaoGpsEntityConverter.toDTOList(localizacoes);
    }

    public LocalizacaoGpsDTO buscarUltimaLocalizacaoPorAtividade(Long idAtividade) {
        Atividade atividade = atividadeService.buscarEntidadePorId(idAtividade);
        Usuario usuarioLogado = securityUtil.getUsuarioLogado();

        if (!atividade.getUsuario().getId().equals(usuarioLogado.getId())) {
            if (!securityUtil.isEquipeResgateOuAdmin()) {
                throw new NaoAutorizadoException("Sem permissão para consultar a última localização desta atividade.");
            }
        }

        LocalizacaoGps ultima = localizacaoGpsRepository.buscarUltimaLocalizacaoPorAtividade(idAtividade)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Nenhuma coordenada registrada para esta atividade."));

        return localizacaoGpsEntityConverter.toDTO(ultima);
    }
}
