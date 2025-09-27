package org.example.back2.repository;

import org.example.back2.model.Cine;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CineRepository extends JpaRepository<Cine, Long> {
    // Consulta personalizada requerida: buscar por nombre
    Optional<Cine> findByNombre(String nombre);
}
