package com.mobydigital.moby.controller;

import com.mobydigital.moby.model.PartidoPolitico;
import com.mobydigital.moby.service.PartidoPoliticoService;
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
@RequestMapping("/partidos")
@Tag(name = "Partidos Políticos", description = "API para la gestión de partidos políticos")
public class PartidoPoliticoController {

    private final PartidoPoliticoService partidoService;

    public PartidoPoliticoController(PartidoPoliticoService partidoService) {
        this.partidoService = partidoService;
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo partido político", description = "Crea un nuevo partido político con los datos proporcionados")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Partido político creado exitosamente",
                    content = @Content(schema = @Schema(implementation = PartidoPolitico.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "409", description = "Ya existe un partido con el mismo nombre o sigla")
    })
    public ResponseEntity<PartidoPolitico> crearPartido(
            @Parameter(description = "Datos del partido político a crear", required = true)
            @Valid @RequestBody PartidoPolitico partido) {
        PartidoPolitico nuevoPartido = partidoService.crearPartido(partido);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPartido);
    }

    @GetMapping
    @Operation(summary = "Obtener todos los partidos políticos", description = "Retorna una lista de todos los partidos políticos registrados")
    @ApiResponse(responseCode = "200", description = "Lista de partidos políticos obtenida exitosamente")
    public ResponseEntity<List<PartidoPolitico>> listarPartidos() {
        List<PartidoPolitico> partidos = partidoService.listarPartidos();
        return ResponseEntity.ok(partidos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un partido político por ID", description = "Retorna un partido político específico basado en su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Partido político encontrado"),
            @ApiResponse(responseCode = "404", description = "Partido político no encontrado")
    })
    public ResponseEntity<PartidoPolitico> obtenerPartido(
            @Parameter(description = "ID del partido político", required = true)
            @PathVariable Long id) {
        return partidoService.obtenerPartido(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un partido político", description = "Elimina un partido político específico basado en su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Partido político eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Partido político no encontrado")
    })
    public ResponseEntity<Void> eliminarPartido(
            @Parameter(description = "ID del partido político a eliminar", required = true)
            @PathVariable Long id) {
        partidoService.eliminarPartido(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar partidos por nombre", description = "Busca partidos políticos cuyo nombre contenga el texto proporcionado")
    @ApiResponse(responseCode = "200", description = "Búsqueda completada exitosamente")
    public ResponseEntity<List<PartidoPolitico>> buscarPartidosPorNombre(
            @Parameter(description = "Texto para buscar en el nombre de los partidos", required = true)
            @RequestParam String nombre) {
        List<PartidoPolitico> partidos = partidoService.buscarPartidosPorNombre(nombre);
        return ResponseEntity.ok(partidos);
    }

    @GetMapping("/count")
    @Operation(summary = "Contar partidos políticos", description = "Retorna el número total de partidos políticos registrados")
    @ApiResponse(responseCode = "200", description = "Conteo realizado exitosamente")
    public ResponseEntity<Long> contarPartidos() {
        Long total = partidoService.contarTotalPartidos();
        return ResponseEntity.ok(total);
    }
}
