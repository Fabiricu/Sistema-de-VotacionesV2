package com.mobydigital.moby.service;

import com.mobydigital.moby.model.PartidoPolitico;
import com.mobydigital.moby.repository.PartidoPoliticoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PartidoPoliticoService {

    private final PartidoPoliticoRepository partidoRepository;

    public PartidoPoliticoService(PartidoPoliticoRepository partidoRepository) {
        this.partidoRepository = partidoRepository;
    }

    public PartidoPolitico crearPartido(PartidoPolitico partido) {
        if (partidoRepository.existsByNombre(partido.getNombre())) {
            throw new IllegalArgumentException("Ya existe un partido con el nombre: " + partido.getNombre());
        }
        if (partidoRepository.existsBySigla(partido.getSigla())) {
            throw new IllegalArgumentException("Ya existe un partido con la sigla: " + partido.getSigla());
        }
        return partidoRepository.save(partido);
    }

    @Transactional(readOnly = true)
    public List<PartidoPolitico> listarPartidos() {
        return partidoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<PartidoPolitico> obtenerPartido(Long id) {
        return partidoRepository.findById(id);
    }

    public void eliminarPartido(Long id) {
        if (!partidoRepository.existsById(id)) {
            throw new IllegalArgumentException("No existe un partido con ID: " + id);
        }
        partidoRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<PartidoPolitico> buscarPartidosPorNombre(String nombre) {
        return partidoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Transactional(readOnly = true)
    public Long contarTotalPartidos() {
        return partidoRepository.countTotalPartidos();
    }

    @Transactional(readOnly = true)
    public boolean existePartidoConNombre(String nombre) {
        return partidoRepository.existsByNombre(nombre);
    }

    @Transactional(readOnly = true)
    public boolean existePartidoConSigla(String sigla) {
        return partidoRepository.existsBySigla(sigla);
    }
}
