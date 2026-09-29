package com.saferoute.api.business.setor;

import com.saferoute.api.converter.EntityConverter;
import com.saferoute.api.dto.SetorBuscaDTO;
import com.saferoute.api.model.SetorBusca;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class SetorBuscaEntityConverter implements EntityConverter<SetorBusca, SetorBuscaDTO> {

    @Override
    public SetorBuscaDTO toDTO(SetorBusca entity) {
        if (entity == null) {
            return null;
        }
        SetorBuscaDTO dto = new SetorBuscaDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setIdSetor(entity.getId());
        if (entity.getOcorrencia() != null) {
            dto.setIdOcorrencia(entity.getOcorrencia().getId());
        }
        if (entity.getEquipe() != null) {
            dto.setIdEquipe(entity.getEquipe().getId());
            dto.setIdentificacaoEquipe(entity.getEquipe().getIdentificacaoEquipe());
        }
        if (entity.getStatusSetor() != null) {
            dto.setStatusSetor(entity.getStatusSetor().name());
            dto.setStatusSetorDescricao(entity.getStatusSetor().getDescricao());
        }
        return dto;
    }

    @Override
    public SetorBusca toEntity(SetorBuscaDTO dto) {
        if (dto == null) {
            return null;
        }
        SetorBusca entity = new SetorBusca();
        BeanUtils.copyProperties(dto, entity);
        entity.setId(dto.getIdSetor());
        return entity;
    }
}
