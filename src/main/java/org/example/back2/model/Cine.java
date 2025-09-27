package org.example.back2.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cine")
public class Cine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String direccion;
    private String telefono;

    @OneToOne(mappedBy = "cine", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private CineDetalle detalle;

    @OneToMany(mappedBy = "cine", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Sala> salas = new ArrayList<>();

    public Cine() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public CineDetalle getDetalle() { return detalle; }
    public void setDetalle(CineDetalle detalle) {
        this.detalle = detalle;
        if (detalle != null) {
            detalle.setCine(this);
        }
    }

    public List<Sala> getSalas() { return salas; }
    public void setSalas(List<Sala> salas) { this.salas = salas; }

    // Helpers para mantener la relación
    public void addSala(Sala sala) {
        salas.add(sala);
        sala.setCine(this);
    }

    public void removeSala(Sala sala) {
        salas.remove(sala);
        sala.setCine(null);
    }
}
