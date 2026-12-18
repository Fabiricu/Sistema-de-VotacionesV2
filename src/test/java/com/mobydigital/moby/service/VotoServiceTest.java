package com.mobydigital.moby.service;

import com.mobydigital.moby.dto.EstadisticasResponse;
import com.mobydigital.moby.model.Candidato;
import com.mobydigital.moby.model.PartidoPolitico;
import com.mobydigital.moby.model.Voto;
import com.mobydigital.moby.repository.VotoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class VotoServiceTest {

    @Mock
    private VotoRepository votoRepository;

    @Mock
    private CandidatoService candidatoService;

    @InjectMocks
    private VotoService votoService;

    private Candidato candidato;
    private PartidoPolitico partido;
    private Voto voto;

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
    }

    @Test
    void registrarVoto_Success() {
        // Given
        when(candidatoService.obtenerCandidato(1L)).thenReturn(Optional.of(candidato));
        when(votoRepository.save(any(Voto.class))).thenReturn(voto);

        // When
        Voto result = votoService.registrarVoto(1L);

        // Then
        assertNotNull(result);
        assertEquals(voto.getId(), result.getId());
        assertEquals(candidato, result.getCandidato());

        verify(candidatoService, times(1)).obtenerCandidato(1L);
        verify(votoRepository, times(1)).save(any(Voto.class));
    }

    @Test
    void registrarVoto_WhenCandidatoNotFound_ShouldThrowException() {
        // Given
        when(candidatoService.obtenerCandidato(1L)).thenReturn(Optional.empty());

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> votoService.registrarVoto(1L));

        assertEquals("Candidato no encontrado con ID: 1", exception.getMessage());

        verify(candidatoService, times(1)).obtenerCandidato(1L);
        verify(votoRepository, never()).save(any(Voto.class));
    }

    @Test
    void contarVotosPorCandidato_Success() {
        // Given
        when(votoRepository.countByCandidatoId(1L)).thenReturn(150L);

        // When
        Long result = votoService.contarVotosPorCandidato(1L);

        // Then
        assertEquals(150L, result);
        verify(votoRepository, times(1)).countByCandidatoId(1L);
    }

    @Test
    void contarVotosPorPartido_Success() {
        // Given
        when(votoRepository.countByCandidatoPartidoId(1L)).thenReturn(500L);

        // When
        Long result = votoService.contarVotosPorPartido(1L);

        // Then
        assertEquals(500L, result);
        verify(votoRepository, times(1)).countByCandidatoPartidoId(1L);
    }

    @Test
    void obtenerEstadisticasVotos_Success() {
        // Given
        Candidato candidato2 = new Candidato();
        candidato2.setId(2L);
        candidato2.setNombreCompleto("María García");

        PartidoPolitico partido2 = new PartidoPolitico();
        partido2.setId(2L);
        partido2.setNombre("Otro Partido");
        partido2.setSigla("OP");

        candidato2.setPartido(partido2);

        Object[] resultadoCandidato1 = new Object[]{candidato, 150L};
        Object[] resultadoCandidato2 = new Object[]{candidato2, 120L};
        Object[] resultadoPartido1 = new Object[]{partido, 270L};
        Object[] resultadoPartido2 = new Object[]{partido2, 130L};

        List<Object[]> resultadosCandidatos = Arrays.asList(resultadoCandidato1, resultadoCandidato2);
        List<Object[]> resultadosPartidos = Arrays.asList(resultadoPartido1, resultadoPartido2);

        when(votoRepository.countVotosPorCandidato()).thenReturn(resultadosCandidatos);
        when(votoRepository.countVotosPorPartido()).thenReturn(resultadosPartidos);
        when(votoRepository.count()).thenReturn(400L);

        // When
        EstadisticasResponse result = votoService.obtenerEstadisticasVotos();

        // Then
        assertNotNull(result);
        assertEquals(400L, result.getTotalVotos());

        // Verificar votos por candidato
        assertEquals(2, result.getVotosPorCandidato().size());
        assertEquals(150L, result.getVotosPorCandidato().get("Juan Pérez (PD)"));
        assertEquals(120L, result.getVotosPorCandidato().get("María García (OP)"));

        // Verificar votos por partido
        assertEquals(2, result.getVotosPorPartido().size());
        assertEquals(270L, result.getVotosPorPartido().get("Partido Demo (PD)"));
        assertEquals(130L, result.getVotosPorPartido().get("Otro Partido (OP)"));

        verify(votoRepository, times(1)).countVotosPorCandidato();
        verify(votoRepository, times(1)).countVotosPorPartido();
        verify(votoRepository, times(1)).count();
    }

    @Test
    void obtenerEstadisticasVotos_WhenNoVotes_ShouldReturnEmptyStats() {
        // Given
        when(votoRepository.countVotosPorCandidato()).thenReturn(Arrays.asList());
        when(votoRepository.countVotosPorPartido()).thenReturn(Arrays.asList());
        when(votoRepository.count()).thenReturn(0L);

        // When
        EstadisticasResponse result = votoService.obtenerEstadisticasVotos();

        // Then
        assertNotNull(result);
        assertEquals(0L, result.getTotalVotos());
        assertTrue(result.getVotosPorCandidato().isEmpty());
        assertTrue(result.getVotosPorPartido().isEmpty());

        verify(votoRepository, times(1)).countVotosPorCandidato();
        verify(votoRepository, times(1)).countVotosPorPartido();
        verify(votoRepository, times(1)).count();
    }

    @Test
    void obtenerEstadisticasVotos_WithSingleCandidateAndParty_ShouldFormatNamesCorrectly() {
        // Given
        Object[] resultadoCandidato = new Object[]{candidato, 150L};
        Object[] resultadoPartido = new Object[]{partido, 150L};

        // Corrección: Especificar el tipo genérico explícitamente
        List<Object[]> resultadosCandidatos = Arrays.<Object[]>asList(resultadoCandidato);
        List<Object[]> resultadosPartidos = Arrays.<Object[]>asList(resultadoPartido);

        when(votoRepository.countVotosPorCandidato()).thenReturn(resultadosCandidatos);
        when(votoRepository.countVotosPorPartido()).thenReturn(resultadosPartidos);
        when(votoRepository.count()).thenReturn(150L);

        // When
        EstadisticasResponse result = votoService.obtenerEstadisticasVotos();

        // Then
        assertNotNull(result);
        assertEquals(150L, result.getTotalVotos());
        assertEquals(1, result.getVotosPorCandidato().size());
        assertEquals(1, result.getVotosPorPartido().size());
        assertTrue(result.getVotosPorCandidato().containsKey("Juan Pérez (PD)"));
        assertTrue(result.getVotosPorPartido().containsKey("Partido Demo (PD)"));
    }

    @Test
    void obtenerTodosLosVotos_Success() {
        // Given
        List<Voto> votos = Arrays.asList(voto);
        when(votoRepository.findAllOrderByFechaDesc()).thenReturn(votos);

        // When
        List<Voto> result = votoService.obtenerTodosLosVotos();

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(voto.getId(), result.get(0).getId());
        verify(votoRepository, times(1)).findAllOrderByFechaDesc();
    }

    @Test
    void obtenerTodosLosVotos_WhenEmpty_ShouldReturnEmptyList() {
        // Given
        when(votoRepository.findAllOrderByFechaDesc()).thenReturn(Arrays.asList());

        // When
        List<Voto> result = votoService.obtenerTodosLosVotos();

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(votoRepository, times(1)).findAllOrderByFechaDesc();
    }

    @Test
    void contarTotalVotos_Success() {
        // Given
        when(votoRepository.count()).thenReturn(1000L);

        // When
        Long result = votoService.contarTotalVotos();

        // Then
        assertEquals(1000L, result);
        verify(votoRepository, times(1)).count();
    }

    @Test
    void contarTotalVotos_WhenZero_ShouldReturnZero() {
        // Given
        when(votoRepository.count()).thenReturn(0L);

        // When
        Long result = votoService.contarTotalVotos();

        // Then
        assertEquals(0L, result);
        verify(votoRepository, times(1)).count();
    }

    @Test
    void registrarVoto_ShouldCreateVotoWithCorrectCandidato() {
        // Given
        when(candidatoService.obtenerCandidato(1L)).thenReturn(Optional.of(candidato));
        when(votoRepository.save(any(Voto.class))).thenAnswer(invocation -> {
            Voto votoGuardado = invocation.getArgument(0);
            votoGuardado.setId(1L);
            return votoGuardado;
        });

        // When
        Voto result = votoService.registrarVoto(1L);

        // Then
        assertNotNull(result);
        assertEquals(candidato, result.getCandidato());
        assertNotNull(result.getFechaEmision());

        verify(candidatoService, times(1)).obtenerCandidato(1L);
        verify(votoRepository, times(1)).save(any(Voto.class));
    }

    @Test
    void contarVotosPorCandidato_WhenZeroVotes_ShouldReturnZero() {
        // Given
        when(votoRepository.countByCandidatoId(1L)).thenReturn(0L);

        // When
        Long result = votoService.contarVotosPorCandidato(1L);

        // Then
        assertEquals(0L, result);
        verify(votoRepository, times(1)).countByCandidatoId(1L);
    }

    @Test
    void contarVotosPorPartido_WhenZeroVotes_ShouldReturnZero() {
        // Given
        when(votoRepository.countByCandidatoPartidoId(1L)).thenReturn(0L);

        // When
        Long result = votoService.contarVotosPorPartido(1L);

        // Then
        assertEquals(0L, result);
        verify(votoRepository, times(1)).countByCandidatoPartidoId(1L);
    }
}