package com.mobydigital.moby.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de Gestión de Votaciones API")
                        .version("1.0")
                        .description("API REST para gestionar partidos políticos, candidatos y votos")
                        .contact(new Contact()
                                .name("Equipo de Desarrollo")
                                .email("desarrollo@votaciones.com")
                                .url("https://github.com/tu-usuario/votaciones-backend")));
    }
}