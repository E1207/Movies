package com.formation.films.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.formation.films.domain.dto.FilmCreateRequest;

/**
 * Tests d'intégration — exécutés par Maven Failsafe (nom terminant par IT).
 * Charge le contexte Spring complet avec H2 en mémoire (profil dev).
 */
@SpringBootTest(classes = FilmsApplication.class)
@AutoConfigureMockMvc
@ActiveProfiles("dev")
class FilmControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateFilm_andReturn201() throws Exception {
        FilmCreateRequest req = new FilmCreateRequest(
                "The Dark Knight", 2008, 152, "Christopher Nolan");

        mockMvc.perform(post("/api/films")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.titre").value("The Dark Knight"))
                .andExpect(jsonPath("$.annee").value(2008))
                .andExpect(jsonPath("$.realisateurNom").value("Christopher Nolan"))
                .andExpect(header().exists("Location"));
    }

    @Test
    void shouldReturn400_whenTitreIsBlank() throws Exception {
        FilmCreateRequest req = new FilmCreateRequest("", 2008, 152, "Christopher Nolan");

        mockMvc.perform(post("/api/films")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturn404_whenFilmNotFound() throws Exception {
        mockMvc.perform(get("/api/films/99999"))
                .andExpect(status().isNotFound());
    }
}
