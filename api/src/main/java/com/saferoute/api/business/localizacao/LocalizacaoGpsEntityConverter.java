package com.saferoute.api.business.localizacao;

import com.saferoute.api.converter.EntityConverter;
import com.saferoute.api.dto.LocalizacaoGpsDTO;
import com.saferoute.api.model.LocalizacaoGps;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class LocalizacaoGpsEntityConverter implements EntityConverter<LocalizacaoGps, LocalizacaoGpsDTO> {

    @Override
    public LocalizacaoGpsDTO toDTO(LocalizacaoGps entity) {
        if (entity == null) {
            return null;
        }
        LocalizacaoGpsDTO dto = new LocalizacaoGpsDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setIdLocalizacao(entity.getId());
        if (entity.getAtividade() != null) {
            dto.setIdAtividade(entity.getAtividade().getId());
        }
        return dto;
    }

    @Override
    public LocalizacaoGps toEntity(LocalizacaoGpsDTO dto) {
        if (dto == null) {
            return null;
        }
        LocalizacaoGps entity = new LocalizacaoGps();
        BeanUtils.copyProperties(dto, entity);
        entity.setId(dto.getIdLocalizacao());
        return entity;
    }
}
