package com.example.cuentasmovimientos.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BaseMapper<E, D> {
    E toEntity(D dto);
    D toDTO(E entity);
}
