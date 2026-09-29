package com.saferoute.api.business.resgate;

import com.saferoute.api.converter.EntityConverter;
import com.saferoute.api.dto.EquipeResgateDTO;
import com.saferoute.api.model.EquipeResgate;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class EquipeResgateEntityConverter implements EntityConverter<EquipeResgate, EquipeResgateDTO> {

    @Override
    public EquipeResgateDTO toDTO(EquipeResgate entity) {
        if (entity == null) {
            return null;
        }
        EquipeResgateDTO dto = new EquipeResgateDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setIdEquipe(entity.getId());
        if (entity.getUsuarioLider() != null) {
            dto.setIdUsuarioLider(entity.getUsuarioLider().getId());
            dto.setNomeUsuarioLider(entity.getUsuarioLider().getNome());
        }
        return dto;
    }

    @Override
    public EquipeResgate toEntity(EquipeResgateDTO dto) {
        if (dto == null) {
            return null;
        }
        EquipeResgate entity = new EquipeResgate();
        BeanUtils.copyProperties(dto, entity);
        entity.setId(dto.getIdEquipe());
        return entity;
    }
}
