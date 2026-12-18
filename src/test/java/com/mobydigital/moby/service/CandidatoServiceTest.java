package com.mobydigital.moby.service;

import com.mobydigital.moby.model.Candidato;
import com.mobydigital.moby.model.PartidoPolitico;
import com.mobydigital.moby.repository.CandidatoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CandidatoServiceTest {

    @Mock
    private CandidatoRepository candidatoRepository;

    @Mock
    private PartidoPoliticoService partidoService;

    @InjectMocks
    private CandidatoService candidatoService;

    private PartidoPolitico partido;
    private Candidato candidato;

    @BeforeEach
    void setUp() {
        partido = new PartidoPolitico("Partido Azul", "PAZ");
        partido.setId(1L);

        candidato = new Candidato("Juan Pérez", partido);
        candidato.setId(1L);
    }

    @Test
    void crearCandidato_ConDatosValidos_DeberiaRetornarCandidatoCreado() {
        // Given
        when(partidoService.obtenerPartido(1L)).thenReturn(Optional.of(partido));
        when(candidatoRepository.existsByNombreCompleto("Juan Pérez")).thenReturn(false);
        when(candidatoRepository.save(any(Candidato.class))).thenReturn(candidato);

        // When
        Candidato resultado = candidatoService.crearCandidato(candidato);

        // Then
        assertNotNull(resultado);
        assertEquals("Juan Pérez", resultado.getNombreCompleto());
        assertEquals(partido, resultado.getPartido());
        verify(candidatoRepository, times(1)).save(candidato);
    }

    @Test
    void crearCandidato_ConPartidoInexistente_DeberiaLanzarExcepcion() {
        // Given -- CORREGIDO: Usar el MISMO ID que en el candidato
        when(partidoService.obtenerPartido(1L)).thenReturn(Optional.empty());

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> candidatoService.crearCandidato(candidato));

        assertEquals("Partido no encontrado con ID: 1", exception.getMessage());
        verify(candidatoRepository, never()).save(any(Candidato.class));
    }

    @Test
    void crearCandidato_ConNombreExistente_DeberiaLanzarExcepcion() {
        // Given
        when(partidoService.obtenerPartido(1L)).thenReturn(Optional.of(partido));
        when(candidatoRepository.existsByNombreCompleto("Juan Pérez")).thenReturn(true);

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> candidatoService.crearCandidato(candidato));

        assertEquals("Ya existe un candidato con el nombre: Juan Pérez", exception.getMessage());
        verify(candidatoRepository, never()).save(any(Candidato.class));
    }

    @Test
    void listarCandidatos_DeberiaRetornarListaDeCandidatos() {
        // Given
        List<Candidato> candidatos = Arrays.asList(candidato);
        when(candidatoRepository.findAllOrderByPartidoAndNombre()).thenReturn(candidatos);

        // When
        List<Candidato> resultado = candidatoService.listarCandidatos();

        // Then
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(candidatoRepository, times(1)).findAllOrderByPartidoAndNombre();
    }

    @Test
    void listarCandidatosPorPartido_DeberiaRetornarCandidatosDelPartido() {
        // Given
        List<Candidato> candidatos = Arrays.asList(candidato);
        when(candidatoRepository.findByPartidoId(1L)).thenReturn(candidatos);

        // When
        List<Candidato> resultado = candidatoService.listarCandidatosPorPartido(1L);

        // Then
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Juan Pérez", resultado.get(0).getNombreCompleto());
    }
}