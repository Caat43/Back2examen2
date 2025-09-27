package org.example.back2.repository;

import org.example.back2.model.CineDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface CineDetalleRepository extends JpaRepository<CineDetalle, Long> {
    // Consulta personalizada: buscar detalles por texto en 'historia'
    @Query("SELECT d FROM CineDetalle d WHERE lower(d.historia) LIKE lower(concat('%', :term, '%'))")
    List<CineDetalle> findByHistoriaContainingIgnoreCase(String term);
}
