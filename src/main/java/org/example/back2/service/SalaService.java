package org.example.back2.service;

import org.example.back2.model.Sala;
import org.example.back2.repository.SalaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SalaService {

    private final SalaRepository salaRepository;

    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    public Sala guardar(Sala sala) {
        return salaRepository.save(sala);
    }

    public List<Sala> findByCapacidadGreaterThan(Integer capacidad) {
        return salaRepository.findByCapacidadGreaterThan(capacidad);
    }
}
