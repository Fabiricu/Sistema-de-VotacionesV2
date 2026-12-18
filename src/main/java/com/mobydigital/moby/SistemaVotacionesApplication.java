package com.mobydigital.moby;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SistemaVotacionesApplication {

	public static void main(String[] args) {
		SpringApplication.run(SistemaVotacionesApplication.class, args);
		System.out.println("✅ Aplicación iniciada - Buscando controladores...");
	}
}