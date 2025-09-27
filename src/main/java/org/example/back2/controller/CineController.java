// src/main/java/org/example/back2/controller/CineController.java
package org.example.back2.controller;

import org.example.back2.dto.CineDTO;
import org.example.back2.mapper.CineMapper;
import org.example.back2.model.Cine;
import org.example.back2.repository.CineRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cines")
public class CineController {

    private final CineRepository cineRepository;

    public CineController(CineRepository cineRepository) {
        this.cineRepository = cineRepository;
    }

    // Crear cine
    @PostMapping
    public CineDTO crearCine(@RequestBody CineDTO cineDTO) {
        Cine cine = CineMapper.toEntity(cineDTO);
        Cine guardado = cineRepository.save(cine);
        return CineMapper.toDTO(guardado);
    }

    // Listar cines
    @GetMapping
    public List<CineDTO> listarCines() {
        return cineRepository.findAll()
                .stream()
                .map(CineMapper::toDTO)
                .collect(Collectors.toList());
    }
}
