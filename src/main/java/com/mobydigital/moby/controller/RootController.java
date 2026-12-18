//package com.mobydigital.moby.controller;
//
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.http.ResponseEntity;
//
//@RestController
//@RequestMapping("/")
//public class RootController {
//
//    @GetMapping
//    public ResponseEntity<String> apiRoot() {
//        return ResponseEntity.ok("""
//            <html>
//            <body>
//                <h1>🗳️ Sistema de Votaciones</h1>
//                <p>Endpoints disponibles:</p>
//                <ul>
//                    <li><a href="/api/partidos">/api/partidos</a></li>
//                    <li><a href="/api/candidatos">/api/candidatos</a></li>
//                    <li><a href="/api/votos/estadisticas">/api/votos/estadisticas</a></li>
//                </ul>
//            </body>
//            </html>
//            """);
//    }
//
//    @GetMapping("/health")
//    public ResponseEntity<String> health() {
//        return ResponseEntity.ok("✅ API funcionando correctamente");
//    }
//}

package com.mobydigital.moby.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;

@RestController
public class RootController {

    @GetMapping("/")
    public ResponseEntity<String> apiRoot() {
        return ResponseEntity.ok("""
            {
                "message": "Sistema de Votaciones API - Mobydigital",
                "status": "RUNNING",
                "endpoints": {
                    "partidos": "/api/partidos",
                    "candidatos": "/api/candidatos",
                    "votos_estadisticas": "/api/votos/estadisticas",
                    "h2_console": "/api/h2-console",
                    "swagger_ui": "/api/swagger-ui.html",
                    "health": "/api/health"
                }
            }
            """);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("✅ HEALTH CHECK - Sistema Mobydigital funcionando");
    }
}