package com.saferoute.api.business.atividade;

import com.saferoute.api.converter.EntityConverter;
import com.saferoute.api.dto.AtividadeCadastroDTO;
import com.saferoute.api.dto.AtividadeDTO;
import com.saferoute.api.model.Atividade;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class AtividadeEntityConverter implements EntityConverter<Atividade, AtividadeDTO> {

    @Override
    public AtividadeDTO toDTO(Atividade entity) {
        if (entity == null) {
            return null;
        }
        AtividadeDTO dto = new AtividadeDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setIdAtividade(entity.getId());
        if (entity.getUsuario() != null) {
            dto.setIdUsuario(entity.getUsuario().getId());
            dto.setNomeUsuario(entity.getUsuario().getNome());
        }
        if (entity.getStatusAtividade() != null) {
            dto.setStatusAtividade(entity.getStatusAtividade().name());
        }
        return dto;
    }

    @Override
    public Atividade toEntity(AtividadeDTO dto) {
        if (dto == null) {
            return null;
        }
        Atividade entity = new Atividade();
        BeanUtils.copyProperties(dto, entity);
        entity.setId(dto.getIdAtividade());
        return entity;
    }

    public Atividade fromCadastroDTO(AtividadeCadastroDTO dto) {
        if (dto == null) {
            return null;
        }
        Atividade entity = new Atividade();
        entity.setTrilhaRegiao(dto.getTrilhaRegiao());
        entity.setHorarioInicio(dto.getHorarioInicio());
        entity.setPrevisaoRetorno(dto.getPrevisaoRetorno());
        entity.setPossuiAcampamento(dto.getPossuiAcampamento() != null ? dto.getPossuiAcampamento() : Boolean.FALSE);
        entity.setQuantidadeParticipantes(dto.getQuantidadeParticipantes() != null ? dto.getQuantidadeParticipantes() : 1);
        entity.setPresencaMenores(dto.getPresencaMenores() != null ? dto.getPresencaMenores() : Boolean.FALSE);
        entity.setIdadesMenores(dto.getIdadesMenores());
        return entity;
    }
}
