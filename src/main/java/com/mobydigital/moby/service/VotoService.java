package com.mobydigital.moby.service;

import com.mobydigital.moby.dto.EstadisticasResponse;
import com.mobydigital.moby.model.Candidato;
import com.mobydigital.moby.model.Voto;
import com.mobydigital.moby.repository.VotoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class VotoService {

    private final VotoRepository votoRepository;
    private final CandidatoService candidatoService;

    public VotoService(VotoRepository votoRepository, CandidatoService candidatoService) {
        this.votoRepository = votoRepository;
        this.candidatoService = candidatoService;
    }

    public Voto registrarVoto(Long candidatoId) {
        // Validar que el candidato existe
        Candidato candidato = candidatoService.obtenerCandidato(candidatoId)
                .orElseThrow(() -> new IllegalArgumentException("Candidato no encontrado con ID: " + candidatoId));

        Voto voto = new Voto(candidato);
        return votoRepository.save(voto);
    }

    @Transactional(readOnly = true)
    public Long contarVotosPorCandidato(Long candidatoId) {
        return votoRepository.countByCandidatoId(candidatoId);
    }

    @Transactional(readOnly = true)
    public Long contarVotosPorPartido(Long partidoId) {
        return votoRepository.countByCandidatoPartidoId(partidoId);
    }

    @Transactional(readOnly = true)
    public EstadisticasResponse obtenerEstadisticasVotos() {
        Map<String, Object> votosPorCandidato = new HashMap<>();
        Map<String, Object> votosPorPartido = new HashMap<>();

        // Obtener votos por candidato
        List<Object[]> resultadosCandidatos = votoRepository.countVotosPorCandidato();
        for (Object[] resultado : resultadosCandidatos) {
            Candidato candidato = (Candidato) resultado[0];
            Long count = (Long) resultado[1];
            votosPorCandidato.put(candidato.getNombreCompleto() + " (" + candidato.getPartido().getSigla() + ")", count);
        }

        // Obtener votos por partido
        List<Object[]> resultadosPartidos = votoRepository.countVotosPorPartido();
        for (Object[] resultado : resultadosPartidos) {
            com.mobydigital.moby.model.PartidoPolitico partido = (com.mobydigital.moby.model.PartidoPolitico) resultado[0];
            Long count = (Long) resultado[1];
            votosPorPartido.put(partido.getNombre() + " (" + partido.getSigla() + ")", count);
        }

        Long totalVotos = votoRepository.count();

        return new EstadisticasResponse(votosPorCandidato, votosPorPartido, totalVotos);
    }

    @Transactional(readOnly = true)
    public List<Voto> obtenerTodosLosVotos() {
        return votoRepository.findAllOrderByFechaDesc();
    }

    @Transactional(readOnly = true)
    public Long contarTotalVotos() {
        return votoRepository.count();
    }
}
