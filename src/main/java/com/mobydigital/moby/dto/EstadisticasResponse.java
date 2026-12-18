package com.mobydigital.moby.dto;

import java.util.Map;

public class EstadisticasResponse {

    private Map<String, Object> votosPorCandidato;
    private Map<String, Object> votosPorPartido;
    private Long totalVotos;

    // Constructores
    public EstadisticasResponse() {}

    public EstadisticasResponse(Map<String, Object> votosPorCandidato,
                                Map<String, Object> votosPorPartido,
                                Long totalVotos) {
        this.votosPorCandidato = votosPorCandidato;
        this.votosPorPartido = votosPorPartido;
        this.totalVotos = totalVotos;
    }

    // Getters y Setters
    public Map<String, Object> getVotosPorCandidato() { return votosPorCandidato; }
    public void setVotosPorCandidato(Map<String, Object> votosPorCandidato) {
        this.votosPorCandidato = votosPorCandidato;
    }

    public Map<String, Object> getVotosPorPartido() { return votosPorPartido; }
    public void setVotosPorPartido(Map<String, Object> votosPorPartido) {
        this.votosPorPartido = votosPorPartido;
    }

    public Long getTotalVotos() { return totalVotos; }
    public void setTotalVotos(Long totalVotos) { this.totalVotos = totalVotos; }
}
