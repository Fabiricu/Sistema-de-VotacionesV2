package com.mobydigital.moby.controller;

import com.mobydigital.moby.dto.EstadisticasResponse;
import com.mobydigital.moby.dto.VotoRequest;
import com.mobydigital.moby.model.Voto;
import com.mobydigital.moby.service.VotoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/votos")
@Tag(name = "Votos", description = "API para la gestión de votos")
public class VotoController {

    private final VotoService votoService;

    public VotoController(VotoService votoService) {
        this.votoService = votoService;
    }

    @PostMapping
    @Operation(summary = "Registrar un voto", description = "Registra un nuevo voto para un candidato específico")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Voto registrado exitosamente",
                    content = @Content(schema = @Schema(implementation = Voto.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Candidato no encontrado")
    })
    public ResponseEntity<Voto> registrarVoto(
            @Parameter(description = "Datos del voto a registrar", required = true)
            @Valid @RequestBody VotoRequest votoRequest) {
        Voto voto = votoService.registrarVoto(votoRequest.getCandidatoId());
        return ResponseEntity.status(HttpStatus.CREATED).body(voto);
    }

    @GetMapping("/estadisticas")
    @Operation(summary = "Obtener estadísticas de votos", description = "Retorna estadísticas completas de los votos registrados")
    @ApiResponse(responseCode = "200", description = "Estadísticas obtenidas exitosamente")
    public ResponseEntity<EstadisticasResponse> obtenerEstadisticas() {
        EstadisticasResponse estadisticas = votoService.obtenerEstadisticasVotos();
        return ResponseEntity.ok(estadisticas);
    }

    @GetMapping("/candidato/{candidatoId}/count")
    @Operation(summary = "Contar votos por candidato", description = "Retorna el número total de votos para un candidato específico")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Conteo realizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Candidato no encontrado")
    })
    public ResponseEntity<Long> contarVotosPorCandidato(
            @Parameter(description = "ID del candidato", required = true)
            @PathVariable Long candidatoId) {
        Long count = votoService.contarVotosPorCandidato(candidatoId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/partido/{partidoId}/count")
    @Operation(summary = "Contar votos por partido", description = "Retorna el número total de votos para un partido político específico")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Conteo realizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Partido político no encontrado")
    })
    public ResponseEntity<Long> contarVotosPorPartido(
            @Parameter(description = "ID del partido político", required = true)
            @PathVariable Long partidoId) {
        Long count = votoService.contarVotosPorPartido(partidoId);
        return ResponseEntity.ok(count);
    }

    @GetMapping
    @Operation(summary = "Obtener todos los votos", description = "Retorna una lista de todos los votos registrados ordenados por fecha")
    @ApiResponse(responseCode = "200", description = "Lista de votos obtenida exitosamente")
    public ResponseEntity<List<Voto>> obtenerTodosLosVotos() {
        List<Voto> votos = votoService.obtenerTodosLosVotos();
        return ResponseEntity.ok(votos);
    }

    @GetMapping("/count")
    @Operation(summary = "Contar total de votos", description = "Retorna el número total de votos registrados")
    @ApiResponse(responseCode = "200", description = "Conteo realizado exitosamente")
    public ResponseEntity<Long> contarTotalVotos() {
        Long total = votoService.contarTotalVotos();
        return ResponseEntity.ok(total);
    }
}
