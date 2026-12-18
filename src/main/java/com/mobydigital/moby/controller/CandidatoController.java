package com.mobydigital.moby.controller;

import com.mobydigital.moby.model.Candidato;
import com.mobydigital.moby.service.CandidatoService;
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
@RequestMapping("/candidatos")
@Tag(name = "Candidatos", description = "API para la gestión de candidatos")
public class CandidatoController {

    private final CandidatoService candidatoService;

    public CandidatoController(CandidatoService candidatoService) {
        this.candidatoService = candidatoService;
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo candidato", description = "Crea un nuevo candidato asociado a un partido político")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Candidato creado exitosamente",
                    content = @Content(schema = @Schema(implementation = Candidato.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Partido político no encontrado"),
            @ApiResponse(responseCode = "409", description = "Ya existe un candidato con el mismo nombre")
    })
    public ResponseEntity<Candidato> crearCandidato(
            @Parameter(description = "Datos del candidato a crear", required = true)
            @Valid @RequestBody Candidato candidato) {
        Candidato nuevoCandidato = candidatoService.crearCandidato(candidato);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCandidato);
    }

    @GetMapping
    @Operation(summary = "Obtener todos los candidatos", description = "Retorna una lista de todos los candidatos ordenados por partido y nombre")
    @ApiResponse(responseCode = "200", description = "Lista de candidatos obtenida exitosamente")
    public ResponseEntity<List<Candidato>> listarCandidatos() {
        List<Candidato> candidatos = candidatoService.listarCandidatos();
        return ResponseEntity.ok(candidatos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un candidato por ID", description = "Retorna un candidato específico basado en su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Candidato encontrado"),
            @ApiResponse(responseCode = "404", description = "Candidato no encontrado")
    })
    public ResponseEntity<Candidato> obtenerCandidato(
            @Parameter(description = "ID del candidato", required = true)
            @PathVariable Long id) {
        return candidatoService.obtenerCandidato(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un candidato", description = "Elimina un candidato específico basado en su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Candidato eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Candidato no encontrado")
    })
    public ResponseEntity<Void> eliminarCandidato(
            @Parameter(description = "ID del candidato a eliminar", required = true)
            @PathVariable Long id) {
        candidatoService.eliminarCandidato(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/partido/{partidoId}")
    @Operation(summary = "Obtener candidatos por partido", description = "Retorna todos los candidatos de un partido político específico")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de candidatos obtenida exitosamente"),
            @ApiResponse(responseCode = "404", description = "Partido político no encontrado")
    })
    public ResponseEntity<List<Candidato>> listarCandidatosPorPartido(
            @Parameter(description = "ID del partido político", required = true)
            @PathVariable Long partidoId) {
        List<Candidato> candidatos = candidatoService.listarCandidatosPorPartido(partidoId);
        return ResponseEntity.ok(candidatos);
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar candidatos por nombre", description = "Busca candidatos cuyo nombre contenga el texto proporcionado")
    @ApiResponse(responseCode = "200", description = "Búsqueda completada exitosamente")
    public ResponseEntity<List<Candidato>> buscarCandidatosPorNombre(
            @Parameter(description = "Texto para buscar en el nombre de los candidatos", required = true)
            @RequestParam String nombre) {
        List<Candidato> candidatos = candidatoService.buscarCandidatosPorNombre(nombre);
        return ResponseEntity.ok(candidatos);
    }

    @GetMapping("/partido/{partidoId}/count")
    @Operation(summary = "Contar candidatos por partido", description = "Retorna el número de candidatos de un partido político específico")
    @ApiResponse(responseCode = "200", description = "Conteo realizado exitosamente")
    public ResponseEntity<Long> contarCandidatosPorPartido(
            @Parameter(description = "ID del partido político", required = true)
            @PathVariable Long partidoId) {
        Long total = candidatoService.contarCandidatosPorPartido(partidoId);
        return ResponseEntity.ok(total);
    }
}
