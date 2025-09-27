package org.example.back2.service;

import org.example.back2.model.CineDetalle;
import org.example.back2.repository.CineDetalleRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CineDetalleService {

    private final CineDetalleRepository detalleRepository;

    public CineDetalleService(CineDetalleRepository detalleRepository) {
        this.detalleRepository = detalleRepository;
    }

    public CineDetalle guardar(CineDetalle detalle) {
        return detalleRepository.save(detalle);
    }

    public List<CineDetalle> buscarPorHistoria(String texto) {
        return detalleRepository.findByHistoriaContainingIgnoreCase(texto);
    }
}
