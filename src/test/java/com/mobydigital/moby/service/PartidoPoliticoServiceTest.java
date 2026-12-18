package com.mobydigital.moby.service;

import com.mobydigital.moby.model.PartidoPolitico;
import com.mobydigital.moby.repository.PartidoPoliticoRepository;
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
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PartidoPoliticoServiceTest {

    @Mock
    private PartidoPoliticoRepository partidoRepository;

    @InjectMocks
    private PartidoPoliticoService partidoService;

    private PartidoPolitico partido;

    @BeforeEach
    void setUp() {
        partido = new PartidoPolitico("Partido Azul", "PAZ");
        partido.setId(1L);
    }

    @Test
    void crearPartido_ConDatosValidos_DeberiaRetornarPartidoCreado() {
        // Given
        when(partidoRepository.existsByNombre(anyString())).thenReturn(false);
        when(partidoRepository.existsBySigla(anyString())).thenReturn(false);
        when(partidoRepository.save(any(PartidoPolitico.class))).thenReturn(partido);

        // When
        PartidoPolitico resultado = partidoService.crearPartido(partido);

        // Then
        assertNotNull(resultado);
        assertEquals("Partido Azul", resultado.getNombre());
        assertEquals("PAZ", resultado.getSigla());
        verify(partidoRepository, times(1)).save(partido);
    }

    @Test
    void crearPartido_ConNombreExistente_DeberiaLanzarExcepcion() {
        // Given
        when(partidoRepository.existsByNombre("Partido Azul")).thenReturn(true);

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> partidoService.crearPartido(partido));

        assertEquals("Ya existe un partido con el nombre: Partido Azul", exception.getMessage());
        verify(partidoRepository, never()).save(any(PartidoPolitico.class));
    }

    @Test
    void listarPartidos_DeberiaRetornarListaDePartidos() {
        // Given
        List<PartidoPolitico> partidos = Arrays.asList(partido);
        when(partidoRepository.findAll()).thenReturn(partidos);

        // When
        List<PartidoPolitico> resultado = partidoService.listarPartidos();

        // Then
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(partidoRepository, times(1)).findAll();
    }

    @Test
    void obtenerPartido_ConIdExistente_DeberiaRetornarPartido() {
        // Given
        when(partidoRepository.findById(1L)).thenReturn(Optional.of(partido));

        // When
        Optional<PartidoPolitico> resultado = partidoService.obtenerPartido(1L);

        // Then
        assertTrue(resultado.isPresent());
        assertEquals("Partido Azul", resultado.get().getNombre());
    }

    @Test
    void obtenerPartido_ConIdInexistente_DeberiaRetornarVacio() {
        // Given
        when(partidoRepository.findById(99L)).thenReturn(Optional.empty());

        // When
        Optional<PartidoPolitico> resultado = partidoService.obtenerPartido(99L);

        // Then
        assertFalse(resultado.isPresent());
    }

    @Test
    void eliminarPartido_ConIdExistente_DeberiaEliminarPartido() {
        // Given
        when(partidoRepository.existsById(1L)).thenReturn(true);

        // When
        partidoService.eliminarPartido(1L);

        // Then
        verify(partidoRepository, times(1)).deleteById(1L);
    }

    @Test
    void eliminarPartido_ConIdInexistente_DeberiaLanzarExcepcion() {
        // Given
        when(partidoRepository.existsById(99L)).thenReturn(false);

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> partidoService.eliminarPartido(99L));

        assertEquals("No existe un partido con ID: 99", exception.getMessage());
        verify(partidoRepository, never()).deleteById(anyLong());
    }
}
