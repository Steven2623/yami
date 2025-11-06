package org.cineticketapi.mapper;

import org.cineticketapi.dto.GeneroDto;
import org.cineticketapi.model.Genero;

public class GeneroMapper {

    public static GeneroDto toDto(Genero entity) {
        if (entity == null) return null;

        return GeneroDto.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .descripcion(entity.getDescripcion())
                .build();
    }

    public static Genero toEntity(GeneroDto dto) {
        if (dto == null) return null;

        return Genero.builder()
                .id(dto.getId())
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .build();
    }

    public static void updateEntity(Genero entity, GeneroDto dto) {
        if (dto == null || entity == null) return;

        if (dto.getNombre() != null) entity.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) entity.setDescripcion(dto.getDescripcion());
    }
}
