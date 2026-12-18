package com.mobydigital.moby.config;

import com.mobydigital.moby.model.PartidoPolitico;
import com.mobydigital.moby.model.Candidato;
import com.mobydigital.moby.service.PartidoPoliticoService;
import com.mobydigital.moby.service.CandidatoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final PartidoPoliticoService partidoService;
    private final CandidatoService candidatoService;

    public DataLoader(PartidoPoliticoService partidoService, CandidatoService candidatoService) {
        this.partidoService = partidoService;
        this.candidatoService = candidatoService;
    }

    @Override
    public void run(String... args) throws Exception {
        // Cargar datos de prueba solo si no existen partidos
        if (partidoService.contarTotalPartidos() == 0) {
            cargarDatosDePrueba();
        }
    }

    private void cargarDatosDePrueba() {
        // Crear partidos políticos
        PartidoPolitico partido1 = partidoService.crearPartido(new PartidoPolitico("Partido Azul", "PAZ"));
        PartidoPolitico partido2 = partidoService.crearPartido(new PartidoPolitico("Partido Verde", "PVER"));
        PartidoPolitico partido3 = partidoService.crearPartido(new PartidoPolitico("Partido Rojo", "PROJ"));

        // Crear candidatos
        candidatoService.crearCandidato(new Candidato("Juan Pérez", partido1));
        candidatoService.crearCandidato(new Candidato("María García", partido1));
        candidatoService.crearCandidato(new Candidato("Carlos López", partido2));
        candidatoService.crearCandidato(new Candidato("Ana Martínez", partido2));
        candidatoService.crearCandidato(new Candidato("Pedro Rodríguez", partido3));
        candidatoService.crearCandidato(new Candidato("Laura Sánchez", partido3));

        System.out.println("Datos de prueba cargados exitosamente");
    }
}
