package com.saferoute.api.business.pontocolaborativo;

import com.saferoute.api.converter.EntityConverter;
import com.saferoute.api.dto.PontoColaborativoCadastroDTO;
import com.saferoute.api.dto.PontoColaborativoDTO;
import com.saferoute.api.enums.TipoPontoColaborativoEnum;
import com.saferoute.api.model.PontoColaborativo;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class PontoColaborativoEntityConverter implements EntityConverter<PontoColaborativo, PontoColaborativoDTO> {

    @Override
    public PontoColaborativoDTO toDTO(PontoColaborativo entity) {
        if (entity == null) {
            return null;
        }
        PontoColaborativoDTO dto = new PontoColaborativoDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setIdPonto(entity.getId());
        if (entity.getUsuario() != null) {
            dto.setIdUsuario(entity.getUsuario().getId());
            dto.setNomeUsuario(entity.getUsuario().getNome());
        }
        if (entity.getTipoPonto() != null) {
            dto.setTipoPonto(entity.getTipoPonto().name());
            dto.setTipoPontoDescricao(entity.getTipoPonto().getDescricao());
        }
        return dto;
    }

    @Override
    public PontoColaborativo toEntity(PontoColaborativoDTO dto) {
        if (dto == null) {
            return null;
        }
        PontoColaborativo entity = new PontoColaborativo();
        BeanUtils.copyProperties(dto, entity);
        entity.setId(dto.getIdPonto());
        return entity;
    }

    public PontoColaborativo fromCadastroDTO(PontoColaborativoCadastroDTO dto) {
        if (dto == null) {
            return null;
        }
        PontoColaborativo entity = new PontoColaborativo();
        entity.setDescricao(dto.getDescricao());
        entity.setLatitude(dto.getLatitude());
        entity.setLongitude(dto.getLongitude());
        if (dto.getTipoPonto() != null) {
            entity.setTipoPonto(TipoPontoColaborativoEnum.valueOf(dto.getTipoPonto().toUpperCase().trim()));
        }
        return entity;
    }
}
