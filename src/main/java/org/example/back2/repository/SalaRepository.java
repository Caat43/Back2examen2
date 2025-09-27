package org.example.back2.repository;

import org.example.back2.model.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalaRepository extends JpaRepository<Sala, Long> {
    // Consulta personalizada: listar salas cuya capacidad sea mayor a X
    List<Sala> findByCapacidadGreaterThan(Integer capacidad);
}
