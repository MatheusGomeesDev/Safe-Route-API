package com.saferoute.api.business.contato;

import com.saferoute.api.converter.EntityConverter;
import com.saferoute.api.dto.ContatoEmergenciaDTO;
import com.saferoute.api.model.ContatoEmergencia;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class ContatoEmergenciaEntityConverter implements EntityConverter<ContatoEmergencia, ContatoEmergenciaDTO> {

    @Override
    public ContatoEmergenciaDTO toDTO(ContatoEmergencia entity) {
        if (entity == null) {
            return null;
        }
        ContatoEmergenciaDTO dto = new ContatoEmergenciaDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setIdContato(entity.getId());
        if (entity.getUsuario() != null) {
            dto.setIdUsuario(entity.getUsuario().getId());
        }
        return dto;
    }

    @Override
    public ContatoEmergencia toEntity(ContatoEmergenciaDTO dto) {
        if (dto == null) {
            return null;
        }
        ContatoEmergencia entity = new ContatoEmergencia();
        BeanUtils.copyProperties(dto, entity);
        entity.setId(dto.getIdContato());
        return entity;
    }
}
