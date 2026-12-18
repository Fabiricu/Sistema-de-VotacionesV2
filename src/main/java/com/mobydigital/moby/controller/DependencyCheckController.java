package com.mobydigital.moby.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;

@RestController
public class DependencyCheckController {

    @GetMapping("/api/check-springdoc")
    public ResponseEntity<String> checkSpringDoc() {
        try {
            // Intentar cargar las clases de SpringDoc
            Class.forName("org.springdoc.core.SpringDocConfiguration");
            Class.forName("org.springdoc.webmvc.ui.SwaggerConfig");

            return ResponseEntity.ok("""
                {
                    "springdoc_status": "DEPENDENCY_LOADED",
                    "endpoints": {
                        "swagger_ui": "http://localhost:8080/api/swagger-ui.html",
                        "api_docs": "http://localhost:8080/api/v3/api-docs"
                    },
                    "next_step": "Check application logs for SpringDoc initialization"
                }
                """);

        } catch (ClassNotFoundException e) {
            return ResponseEntity.ok("""
                {
                    "springdoc_status": "DEPENDENCY_MISSING",
                    "error": "SpringDoc classes not found",
                    "solution": "Add to pom.xml: org.springdoc:springdoc-openapi-starter-webmvc-ui:2.5.0",
                    "command": "Run: mvn clean compile -U"
                }
                """);
        }
    }

    @GetMapping("/api/check-dependencies")
    public ResponseEntity<String> checkAllDependencies() {
        StringBuilder result = new StringBuilder();
        result.append("Dependency Check:\\n");

        // Verificar SpringDoc
        try {
            Class.forName("org.springdoc.core.SpringDocConfiguration");
            result.append("✅ SpringDoc: PRESENT\\n");
        } catch (ClassNotFoundException e) {
            result.append("❌ SpringDoc: MISSING\\n");
        }

        // Verificar Spring Web
        try {
            Class.forName("org.springframework.web.bind.annotation.RestController");
            result.append("✅ Spring Web: PRESENT\\n");
        } catch (ClassNotFoundException e) {
            result.append("❌ Spring Web: MISSING\\n");
        }

        // Verificar JPA
        try {
            Class.forName("org.springframework.data.jpa.repository.JpaRepository");
            result.append("✅ Spring Data JPA: PRESENT\\n");
        } catch (ClassNotFoundException e) {
            result.append("❌ Spring Data JPA: MISSING\\n");
        }

        return ResponseEntity.ok(result.toString());
    }
}