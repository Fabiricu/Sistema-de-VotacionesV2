package com.mobydigital.moby.controller;

import com.mobydigital.moby.dto.EstadisticasResponse;
import com.mobydigital.moby.dto.VotoRequest;
import com.mobydigital.moby.model.Candidato;
import com.mobydigital.moby.model.PartidoPolitico;
import com.mobydigital.moby.model.Voto;
import com.mobydigital.moby.service.VotoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class VotoControllerTest {

    @Mock
    private VotoService votoService;

    @InjectMocks
    private VotoController votoController;

    private Voto voto;
    private Candidato candidato;
    private PartidoPolitico partido;
    private VotoRequest votoRequest;

    @BeforeEach
    void setUp() {
        partido = new PartidoPolitico();
        partido.setId(1L);
        partido.setNombre("Partido Demo");
        partido.setSigla("PD");

        candidato = new Candidato();
        candidato.setId(1L);
        candidato.setNombreCompleto("Juan Pérez");
        candidato.setPartido(partido);

        voto = new Voto(candidato);
        voto.setId(1L);
        voto.setFechaEmision(LocalDateTime.now());

        votoRequest = new VotoRequest();
        votoRequest.setCandidatoId(1L);
    }

    @Test
    void registrarVoto_Success() {
        // Given
        when(votoService.registrarVoto(1L)).thenReturn(voto);

        // When
        ResponseEntity<Voto> response = votoController.registrarVoto(votoRequest);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(voto.getId(), response.getBody().getId());
        assertEquals(candidato.getId(), response.getBody().getCandidato().getId());

        verify(votoService, times(1)).registrarVoto(1L);
    }

    @Test
    void registrarVoto_WhenCandidatoNotFound_ShouldThrowException() {
        // Given
        when(votoService.registrarVoto(1L))
                .thenThrow(new IllegalArgumentException("Candidato no encontrado con ID: 1"));

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> votoController.registrarVoto(votoRequest));

        assertEquals("Candidato no encontrado con ID: 1", exception.getMessage());
        verify(votoService, times(1)).registrarVoto(1L);
    }

    @Test
    void obtenerEstadisticas_Success() {
        // Given
        Map<String, Object> votosPorCandidato = new HashMap<>();
        votosPorCandidato.put("Juan Pérez (PD)", 150L);
        votosPorCandidato.put("María García (OP)", 120L);

        Map<String, Object> votosPorPartido = new HashMap<>();
        votosPorPartido.put("Partido Demo (PD)", 270L);
        votosPorPartido.put("Otro Partido (OP)", 130L);

        EstadisticasResponse estadisticas = new EstadisticasResponse(votosPorCandidato, votosPorPartido, 400L);

        when(votoService.obtenerEstadisticasVotos()).thenReturn(estadisticas);

        // When
        ResponseEntity<EstadisticasResponse> response = votoController.obtenerEstadisticas();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());

        EstadisticasResponse body = response.getBody();
        assertEquals(2, body.getVotosPorCandidato().size());
        assertEquals(2, body.getVotosPorPartido().size());
        assertEquals(400L, body.getTotalVotos());
        assertTrue(body.getVotosPorCandidato().containsKey("Juan Pérez (PD)"));
        assertTrue(body.getVotosPorPartido().containsKey("Partido Demo (PD)"));

        verify(votoService, times(1)).obtenerEstadisticasVotos();
    }

    @Test
    void obtenerEstadisticas_WhenNoVotes_ShouldReturnEmptyStats() {
        // Given
        Map<String, Object> votosPorCandidato = new HashMap<>();
        Map<String, Object> votosPorPartido = new HashMap<>();
        EstadisticasResponse estadisticas = new EstadisticasResponse(votosPorCandidato, votosPorPartido, 0L);

        when(votoService.obtenerEstadisticasVotos()).thenReturn(estadisticas);

        // When
        ResponseEntity<EstadisticasResponse> response = votoController.obtenerEstadisticas();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());

        EstadisticasResponse body = response.getBody();
        assertTrue(body.getVotosPorCandidato().isEmpty());
        assertTrue(body.getVotosPorPartido().isEmpty());
        assertEquals(0L, body.getTotalVotos());

        verify(votoService, times(1)).obtenerEstadisticasVotos();
    }

    @Test
    void contarVotosPorCandidato_Success() {
        // Given
        when(votoService.contarVotosPorCandidato(1L)).thenReturn(150L);

        // When
        ResponseEntity<Long> response = votoController.contarVotosPorCandidato(1L);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(150L, response.getBody().longValue());

        verify(votoService, times(1)).contarVotosPorCandidato(1L);
    }

    @Test
    void contarVotosPorCandidato_WhenZeroVotes_ShouldReturnZero() {
        // Given
        when(votoService.contarVotosPorCandidato(1L)).thenReturn(0L);

        // When
        ResponseEntity<Long> response = votoController.contarVotosPorCandidato(1L);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0L, response.getBody().longValue());

        verify(votoService, times(1)).contarVotosPorCandidato(1L);
    }

    @Test
    void contarVotosPorPartido_Success() {
        // Given
        when(votoService.contarVotosPorPartido(1L)).thenReturn(500L);

        // When
        ResponseEntity<Long> response = votoController.contarVotosPorPartido(1L);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(500L, response.getBody().longValue());

        verify(votoService, times(1)).contarVotosPorPartido(1L);
    }

    @Test
    void obtenerTodosLosVotos_Success() {
        // Given
        List<Voto> votos = Arrays.asList(voto);
        when(votoService.obtenerTodosLosVotos()).thenReturn(votos);

        // When
        ResponseEntity<List<Voto>> response = votoController.obtenerTodosLosVotos();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals(voto.getId(), response.getBody().get(0).getId());

        verify(votoService, times(1)).obtenerTodosLosVotos();
    }

    @Test
    void obtenerTodosLosVotos_WhenEmpty_ShouldReturnEmptyList() {
        // Given
        when(votoService.obtenerTodosLosVotos()).thenReturn(Arrays.asList());

        // When
        ResponseEntity<List<Voto>> response = votoController.obtenerTodosLosVotos();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());

        verify(votoService, times(1)).obtenerTodosLosVotos();
    }

    @Test
    void contarTotalVotos_Success() {
        // Given
        when(votoService.contarTotalVotos()).thenReturn(1000L);

        // When
        ResponseEntity<Long> response = votoController.contarTotalVotos();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1000L, response.getBody().longValue());

        verify(votoService, times(1)).contarTotalVotos();
    }

    @Test
    void contarTotalVotos_WhenZero_ShouldReturnZero() {
        // Given
        when(votoService.contarTotalVotos()).thenReturn(0L);

        // When
        ResponseEntity<Long> response = votoController.contarTotalVotos();

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0L, response.getBody().longValue());

        verify(votoService, times(1)).contarTotalVotos();
    }

    @Test
    void registrarVoto_WithInvalidRequest_ShouldUseServiceCorrectly() {
        // Given
        VotoRequest request = new VotoRequest();
        request.setCandidatoId(2L);

        Voto nuevoVoto = new Voto(candidato);
        nuevoVoto.setId(2L);

        when(votoService.registrarVoto(2L)).thenReturn(nuevoVoto);

        // When
        ResponseEntity<Voto> response = votoController.registrarVoto(request);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(2L, response.getBody().getId());

        verify(votoService, times(1)).registrarVoto(2L);
    }
}