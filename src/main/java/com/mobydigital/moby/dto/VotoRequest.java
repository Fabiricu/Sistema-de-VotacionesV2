package com.mobydigital.moby.dto;

import jakarta.validation.constraints.NotNull;

public class VotoRequest {

    @NotNull(message = "El ID del candidato es obligatorio")
    private Long candidatoId;

    // Constructores
    public VotoRequest() {}

    public VotoRequest(Long candidatoId) {
        this.candidatoId = candidatoId;
    }

    // Getters y Setters
    public Long getCandidatoId() { return candidatoId; }
    public void setCandidatoId(Long candidatoId) { this.candidatoId = candidatoId; }
}
