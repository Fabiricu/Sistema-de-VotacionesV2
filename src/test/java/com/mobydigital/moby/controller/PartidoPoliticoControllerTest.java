package com.mobydigital.moby.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mobydigital.moby.model.PartidoPolitico;
import com.mobydigital.moby.service.PartidoPoliticoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PartidoPoliticoController.class)
class PartidoPoliticoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PartidoPoliticoService partidoService;

    @Test
    void crearPartido_ConDatosValidos_DeberiaRetornar201() throws Exception {
        // Given
        PartidoPolitico partido = new PartidoPolitico("Partido Azul", "PAZ");
        partido.setId(1L);

        when(partidoService.crearPartido(any(PartidoPolitico.class))).thenReturn(partido);

        // When & Then
        mockMvc.perform(post("/partidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(partido)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Partido Azul"))
                .andExpect(jsonPath("$.sigla").value("PAZ"));
    }

    @Test
    void listarPartidos_DeberiaRetornar200() throws Exception {
        // Given
        PartidoPolitico partido1 = new PartidoPolitico("Partido Azul", "PAZ");
        PartidoPolitico partido2 = new PartidoPolitico("Partido Verde", "PVER");

        when(partidoService.listarPartidos()).thenReturn(Arrays.asList(partido1, partido2));

        // When & Then
        mockMvc.perform(get("/partidos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nombre").value("Partido Azul"))
                .andExpect(jsonPath("$[1].nombre").value("Partido Verde"));
    }

    @Test
    void obtenerPartido_ConIdExistente_DeberiaRetornar200() throws Exception {
        // Given
        PartidoPolitico partido = new PartidoPolitico("Partido Azul", "PAZ");
        partido.setId(1L);

        when(partidoService.obtenerPartido(1L)).thenReturn(Optional.of(partido));

        // When & Then
        mockMvc.perform(get("/partidos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Partido Azul"));
    }

    @Test
    void obtenerPartido_ConIdInexistente_DeberiaRetornar404() throws Exception {
        // Given
        when(partidoService.obtenerPartido(99L)).thenReturn(Optional.empty());

        // When & Then
        mockMvc.perform(get("/partidos/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void eliminarPartido_ConIdExistente_DeberiaRetornar204() throws Exception {
        // Given
        doNothing().when(partidoService).eliminarPartido(1L);

        // When & Then
        mockMvc.perform(delete("/partidos/1"))
                .andExpect(status().isNoContent());

        verify(partidoService, times(1)).eliminarPartido(1L);
    }
}
