package org.example.back2.mapper;

import org.example.back2.dto.CineDTO;
import org.example.back2.model.Cine;

public class CineMapper {

    public static Cine toEntity(CineDTO dto) {
        if (dto == null) return null;
        Cine cine = new Cine();
        cine.setId(dto.getId());
        cine.setNombre(dto.getNombre());
        cine.setDireccion(dto.getDireccion());
        cine.setTelefono(dto.getTelefono());
        return cine;
    }

    public static CineDTO toDTO(Cine cine) {
        if (cine == null) return null;
        CineDTO dto = new CineDTO();
        dto.setId(cine.getId());
        dto.setNombre(cine.getNombre());
        dto.setDireccion(cine.getDireccion());
        dto.setTelefono(cine.getTelefono());
        return dto;
    }
}
