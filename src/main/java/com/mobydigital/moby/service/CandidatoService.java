package com.mobydigital.moby.service;

import com.mobydigital.moby.model.Candidato;
import com.mobydigital.moby.model.PartidoPolitico;
import com.mobydigital.moby.repository.CandidatoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CandidatoService {

    private final CandidatoRepository candidatoRepository;
    private final PartidoPoliticoService partidoService;

    public CandidatoService(CandidatoRepository candidatoRepository, PartidoPoliticoService partidoService) {
        this.candidatoRepository = candidatoRepository;
        this.partidoService = partidoService;
    }

    public Candidato crearCandidato(Candidato candidato) {
        // Validar que el partido existe
        PartidoPolitico partido = partidoService.obtenerPartido(candidato.getPartido().getId())
                .orElseThrow(() -> new IllegalArgumentException("Partido no encontrado con ID: " + candidato.getPartido().getId()));

        // Validar que no existe un candidato con el mismo nombre
        if (candidatoRepository.existsByNombreCompleto(candidato.getNombreCompleto())) {
            throw new IllegalArgumentException("Ya existe un candidato con el nombre: " + candidato.getNombreCompleto());
        }

        candidato.setPartido(partido);
        return candidatoRepository.save(candidato);
    }

    @Transactional(readOnly = true)
    public List<Candidato> listarCandidatos() {
        return candidatoRepository.findAllOrderByPartidoAndNombre();
    }

    @Transactional(readOnly = true)
    public Optional<Candidato> obtenerCandidato(Long id) {
        return candidatoRepository.findById(id);
    }

    public void eliminarCandidato(Long id) {
        if (!candidatoRepository.existsById(id)) {
            throw new IllegalArgumentException("No existe un candidato con ID: " + id);
        }
        candidatoRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Candidato> listarCandidatosPorPartido(Long partidoId) {
        return candidatoRepository.findByPartidoId(partidoId);
    }

    @Transactional(readOnly = true)
    public List<Candidato> buscarCandidatosPorNombre(String nombre) {
        return candidatoRepository.findByNombreCompletoContainingIgnoreCase(nombre);
    }

    @Transactional(readOnly = true)
    public Long contarCandidatosPorPartido(Long partidoId) {
        return candidatoRepository.countByPartidoId(partidoId);
    }
}
