package com.mobydigital.moby.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;

@RestController
public class ApiDocumentationController {

    @GetMapping("/api/documentation")
    public ResponseEntity<String> getDocumentation() {
        return ResponseEntity.ok("""
            {
                "api_name": "Sistema de Gestión de Votaciones",
                "version": "1.0.0",
                "description": "API REST para gestionar partidos políticos, candidatos y votos",
                "endpoints": {
                    "partidos": {
                        "GET /api/partidos": "Listar todos los partidos políticos",
                        "POST /api/partidos": "Crear nuevo partido político",
                        "GET /api/partidos/{id}": "Obtener partido por ID",
                        "DELETE /api/partidos/{id}": "Eliminar partido político",
                        "GET /api/partidos/buscar?nombre={nombre}": "Buscar partidos por nombre"
                    },
                    "candidatos": {
                        "GET /api/candidatos": "Listar todos los candidatos",
                        "POST /api/candidatos": "Crear nuevo candidato",
                        "GET /api/candidatos/{id}": "Obtener candidato por ID",
                        "DELETE /api/candidatos/{id}": "Eliminar candidato",
                        "GET /api/candidatos/partido/{partidoId}": "Candidatos por partido"
                    },
                    "votos": {
                        "POST /api/votos": "Registrar un voto",
                        "GET /api/votos/estadisticas": "Estadísticas de votación",
                        "GET /api/votos/candidato/{candidatoId}/count": "Votos por candidato",
                        "GET /api/votos/partido/{partidoId}/count": "Votos por partido"
                    },
                    "herramientas": {
                        "GET /api/h2-console": "Base de datos H2",
                        "GET /api/documentation": "Esta documentación",
                        "GET /api/health": "Estado de la aplicación"
                    }
                },
                "examples": {
                    "crear_partido": {
                        "method": "POST",
                        "url": "/api/partidos",
                        "body": {
                            "nombre": "Partido Ejemplo",
                            "sigla": "PEX"
                        }
                    },
                    "crear_candidato": {
                        "method": "POST", 
                        "url": "/api/candidatos",
                        "body": {
                            "nombreCompleto": "Juan Pérez",
                            "partido": {
                                "id": 1
                            }
                        }
                    },
                    "registrar_voto": {
                        "method": "POST",
                        "url": "/api/votos", 
                        "body": {
                            "candidatoId": 1
                        }
                    }
                }
            }
            """);
    }
}