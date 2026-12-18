package com.mobydigital.moby.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Table(name = "candidatos")
public class Candidato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre completo es obligatorio")
    @Size(max = 200, message = "El nombre completo no puede exceder los 200 caracteres")
    @Column(name = "nombre_completo", nullable = false, length = 200)
    private String nombreCompleto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partido_id", nullable = false)
    private PartidoPolitico partido;

    // Constructores
    public Candidato() {}

    public Candidato(String nombreCompleto, PartidoPolitico partido) {
        this.nombreCompleto = nombreCompleto;
        this.partido = partido;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public PartidoPolitico getPartido() { return partido; }
    public void setPartido(PartidoPolitico partido) { this.partido = partido; }

    @Override
    public String toString() {
        return "Candidato{" +
                "id=" + id +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", partido=" + (partido != null ? partido.getNombre() : "null") +
                '}';
    }
}
