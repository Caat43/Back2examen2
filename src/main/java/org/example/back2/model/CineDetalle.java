package org.example.back2.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cine_detalle")
public class CineDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String historia;
    private String mision;
    private String vision;

    @OneToOne
    @JoinColumn(name = "cine_id", nullable = false, unique = true)
    private Cine cine;

    public CineDetalle() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getHistoria() { return historia; }
    public void setHistoria(String historia) { this.historia = historia; }

    public String getMision() { return mision; }
    public void setMision(String mision) { this.mision = mision; }

    public String getVision() { return vision; }
    public void setVision(String vision) { this.vision = vision; }

    public Cine getCine() { return cine; }
    public void setCine(Cine cine) { this.cine = cine; }
}
