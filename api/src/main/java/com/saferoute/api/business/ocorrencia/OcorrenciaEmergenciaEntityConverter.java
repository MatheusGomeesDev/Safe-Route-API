package com.saferoute.api.business.ocorrencia;

import com.saferoute.api.converter.EntityConverter;
import com.saferoute.api.dto.OcorrenciaEmergenciaDTO;
import com.saferoute.api.model.OcorrenciaEmergencia;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class OcorrenciaEmergenciaEntityConverter implements EntityConverter<OcorrenciaEmergencia, OcorrenciaEmergenciaDTO> {

    @Override
    public OcorrenciaEmergenciaDTO toDTO(OcorrenciaEmergencia entity) {
        if (entity == null) {
            return null;
        }
        OcorrenciaEmergenciaDTO dto = new OcorrenciaEmergenciaDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setIdOcorrencia(entity.getId());
        if (entity.getAtividade() != null) {
            dto.setIdAtividade(entity.getAtividade().getId());
            dto.setTrilhaRegiao(entity.getAtividade().getTrilhaRegiao());
            if (entity.getAtividade().getUsuario() != null) {
                dto.setIdUsuarioVitima(entity.getAtividade().getUsuario().getId());
                dto.setNomeVitima(entity.getAtividade().getUsuario().getNome());
            }
        }
        if (entity.getUsuarioResponsavel() != null) {
            dto.setIdUsuarioResponsavel(entity.getUsuarioResponsavel().getId());
            dto.setNomeUsuarioResponsavel(entity.getUsuarioResponsavel().getNome());
        }
        if (entity.getStatusOcorrencia() != null) {
            dto.setStatusOcorrencia(entity.getStatusOcorrencia().name());
        }
        return dto;
    }

    @Override
    public OcorrenciaEmergencia toEntity(OcorrenciaEmergenciaDTO dto) {
        if (dto == null) {
            return null;
        }
        OcorrenciaEmergencia entity = new OcorrenciaEmergencia();
        BeanUtils.copyProperties(dto, entity);
        entity.setId(dto.getIdOcorrencia());
        return entity;
    }
}
