package com.mobydigital.moby.controller;

import com.mobydigital.moby.model.Candidato;
import com.mobydigital.moby.model.PartidoPolitico;
import com.mobydigital.moby.service.CandidatoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CandidatoControllerTest {

    @Mock
    private CandidatoService candidatoService;

    @InjectMocks
    private CandidatoController candidatoController;

    private Candidato candidato;
    private PartidoPolitico partido;

    @BeforeEach
    void setUp() {
        partido = new PartidoPolitico();
        partido.setId(1L);
        partido.setNombre("Partido Demo");

        candidato = new Candidato();
        candidato.setId(1L);
        candidato.setNombreCompleto("Juan Pérez");
        candidato.setPartido(partido);
    }

    @Test
    void crearCandidato_Success() {
        // Given
        when(candidatoService.crearCandidato(any(Candidato.class))).thenReturn(candidato);

        // When
        ResponseEntity<Candidato> response = candidatoController.crearCandidato(candidato);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(candidato.getId(), response.getBody().getId());
        assertEquals(candidato.getNombreCompleto(), response.getBody().getNombreCompleto());

        verify(candidatoService, times(1)).crearCandidato(any(Candidato.class));
    }

    @Test
    void crearCandidato_WhenPartidoNotFound_ShouldThrowException() {
        // Given
        when(candidatoService.crearCandidato(any(Candidato.class)))
                .thenThrow(new IllegalArgumentException("Partido no encontrado con ID: 1"));

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> candidatoController.crearCandidato(candidato));

        assertEquals("Partido no encontrado con ID: 1", exception.getMessage());
        verify(candidatoService, times(1)).crearCandidato(any(Candidato.class));
    }

    @Test
    void crearCandidato_WhenNombreDuplicado_ShouldThrowException() {
        // Given
        when(candidatoService.crearCandidato(any(Candidato.class)))
                .thenThrow(new IllegalArgumentException("Ya existe un candidato con el nombre: Juan Pérez"));

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> candidatoController.crearCandidato(candidato));

        assertEquals("Ya existe un candidato con el nombre: Juan Pérez", exception.getMessage());
        verify(candidatoService, times(1)).crearCandidato(any(Candidato.class));
    }

    @Test
    void listarCandidatos_Success() {
        // Given
        List<Candidato> candidatos = Arrays.asList(candidato);
        when(candidatoService.listarCandidatos()).thenReturn(candidatos);

        // When
        ResponseEntity<List<Candidato>> response = candidatoController.listarCandidatos();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals(candidato.getId(), response.getBody().get(0).getId());

        verify(candidatoService, times(1)).listarCandidatos();
    }

    @Test
    void listarCandidatos_WhenEmpty_ShouldReturnEmptyList() {
        // Given
        when(candidatoService.listarCandidatos()).thenReturn(Arrays.asList());

        // When
        ResponseEntity<List<Candidato>> response = candidatoController.listarCandidatos();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());

        verify(candidatoService, times(1)).listarCandidatos();
    }

    @Test
    void obtenerCandidato_Success() {
        // Given
        when(candidatoService.obtenerCandidato(1L)).thenReturn(Optional.of(candidato));

        // When
        ResponseEntity<Candidato> response = candidatoController.obtenerCandidato(1L);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(candidato.getId(), response.getBody().getId());

        verify(candidatoService, times(1)).obtenerCandidato(1L);
    }

    @Test
    void obtenerCandidato_WhenNotFound_ShouldReturnNotFound() {
        // Given
        when(candidatoService.obtenerCandidato(1L)).thenReturn(Optional.empty());

        // When
        ResponseEntity<Candidato> response = candidatoController.obtenerCandidato(1L);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());

        verify(candidatoService, times(1)).obtenerCandidato(1L);
    }

    @Test
    void eliminarCandidato_Success() {
        // Given
        doNothing().when(candidatoService).eliminarCandidato(1L);

        // When
        ResponseEntity<Void> response = candidatoController.eliminarCandidato(1L);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());

        verify(candidatoService, times(1)).eliminarCandidato(1L);
    }

    @Test
    void eliminarCandidato_WhenNotFound_ShouldThrowException() {
        // Given
        doThrow(new IllegalArgumentException("No existe un candidato con ID: 1"))
                .when(candidatoService).eliminarCandidato(1L);

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> candidatoController.eliminarCandidato(1L));

        assertEquals("No existe un candidato con ID: 1", exception.getMessage());
        verify(candidatoService, times(1)).eliminarCandidato(1L);
    }

    @Test
    void listarCandidatosPorPartido_Success() {
        // Given
        List<Candidato> candidatos = Arrays.asList(candidato);
        when(candidatoService.listarCandidatosPorPartido(1L)).thenReturn(candidatos);

        // When
        ResponseEntity<List<Candidato>> response = candidatoController.listarCandidatosPorPartido(1L);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());

        verify(candidatoService, times(1)).listarCandidatosPorPartido(1L);
    }

    @Test
    void buscarCandidatosPorNombre_Success() {
        // Given
        List<Candidato> candidatos = Arrays.asList(candidato);
        when(candidatoService.buscarCandidatosPorNombre("Juan")).thenReturn(candidatos);

        // When
        ResponseEntity<List<Candidato>> response = candidatoController.buscarCandidatosPorNombre("Juan");

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());

        verify(candidatoService, times(1)).buscarCandidatosPorNombre("Juan");
    }

    @Test
    void contarCandidatosPorPartido_Success() {
        // Given
        when(candidatoService.contarCandidatosPorPartido(1L)).thenReturn(5L);

        // When
        ResponseEntity<Long> response = candidatoController.contarCandidatosPorPartido(1L);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(5L, response.getBody().longValue());

        verify(candidatoService, times(1)).contarCandidatosPorPartido(1L);
    }
}