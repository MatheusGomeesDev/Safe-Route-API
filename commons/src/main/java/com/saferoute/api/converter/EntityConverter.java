package com.saferoute.api.converter;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public interface EntityConverter<E, D> {

    D toDTO(E entity);

    E toEntity(D dto);

    default List<D> toDTOList(Collection<E> entities) {
        if (entities == null) {
            return List.of();
        }
        return entities.stream().map(this::toDTO).collect(Collectors.toList());
    }

    default List<E> toEntityList(Collection<D> dtos) {
        if (dtos == null) {
            return List.of();
        }
        return dtos.stream().map(this::toEntity).collect(Collectors.toList());
    }
}
