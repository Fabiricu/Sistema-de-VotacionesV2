package com.mobydigital.moby.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RestController;

@Configuration
public class ScanConfig {

    @Bean
    public String debugScan() {
        System.out.println("=== DEBUG: SPRING COMPONENT SCAN ===");
        System.out.println("Base package: com.mobydigital.moby");

        // Verificar si los controladores están en el classpath
        try {
            Class.forName("com.mobydigital.moby.controller.PartidoPoliticoController");
            System.out.println("✅ PartidoPoliticoController encontrado");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ PartidoPoliticoController NO encontrado");
        }

        try {
            Class.forName("com.mobydigital.moby.controller.DependencyCheckController");
            System.out.println("✅ DependencyCheckController encontrado");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ DependencyCheckController NO encontrado");
        }

        System.out.println("=== FIN DEBUG ===");
        return "scan-debug";
    }
}
