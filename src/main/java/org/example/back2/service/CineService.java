package org.example.back2.service;

import org.example.back2.model.Cine;
import org.example.back2.repository.CineRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CineService {

    private final CineRepository cineRepository;

    public CineService(CineRepository cineRepository) {
        this.cineRepository = cineRepository;
    }

    public Cine guardar(Cine cine) {
        return cineRepository.save(cine);
    }

    public List<Cine> listarTodos() {
        return cineRepository.findAll();
    }

    public Optional<Cine> buscarPorNombre(String nombre) {
        return cineRepository.findByNombre(nombre);
    }
}
