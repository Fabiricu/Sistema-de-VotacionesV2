package com.mobydigital.moby.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "votos")
public class Voto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidato_id", nullable = false)
    private Candidato candidato;

    @Column(name = "fecha_emision", nullable = false)
    private LocalDateTime fechaEmision;

    // Constructores
    public Voto() {
        this.fechaEmision = LocalDateTime.now();
    }

    public Voto(Candidato candidato) {
        this.candidato = candidato;
        this.fechaEmision = LocalDateTime.now();
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Candidato getCandidato() { return candidato; }
    public void setCandidato(Candidato candidato) { this.candidato = candidato; }

    public LocalDateTime getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDateTime fechaEmision) { this.fechaEmision = fechaEmision; }

    @Override
    public String toString() {
        return "Voto{" +
                "id=" + id +
                ", candidato=" + (candidato != null ? candidato.getNombreCompleto() : "null") +
                ", fechaEmision=" + fechaEmision +
                '}';
    }
}