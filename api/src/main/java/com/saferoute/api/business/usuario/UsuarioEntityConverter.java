package com.saferoute.api.business.usuario;

import com.saferoute.api.converter.EntityConverter;
import com.saferoute.api.dto.UsuarioCadastroDTO;
import com.saferoute.api.dto.UsuarioDTO;
import com.saferoute.api.model.Usuario;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class UsuarioEntityConverter implements EntityConverter<Usuario, UsuarioDTO> {

    @Override
    public UsuarioDTO toDTO(Usuario entity) {
        if (entity == null) {
            return null;
        }
        UsuarioDTO dto = new UsuarioDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setIdUsuario(entity.getId());
        if (entity.getPerfil() != null) {
            dto.setIdPerfil(entity.getPerfil().getId());
            dto.setNomePerfil(entity.getPerfil().getNomePerfil().name());
        }
        return dto;
    }

    @Override
    public Usuario toEntity(UsuarioDTO dto) {
        if (dto == null) {
            return null;
        }
        Usuario entity = new Usuario();
        BeanUtils.copyProperties(dto, entity);
        entity.setId(dto.getIdUsuario());
        return entity;
    }

    public Usuario fromCadastroDTO(UsuarioCadastroDTO dto) {
        if (dto == null) {
            return null;
        }
        Usuario entity = new Usuario();
        entity.setNome(dto.getNome());
        entity.setEmailLogin(dto.getEmailLogin());
        entity.setDataNascimento(dto.getDataNascimento());
        entity.setPais(dto.getPais());
        entity.setEstado(dto.getEstado());
        entity.setCidade(dto.getCidade());
        entity.setEndereco(dto.getEndereco());
        return entity;
    }
}
