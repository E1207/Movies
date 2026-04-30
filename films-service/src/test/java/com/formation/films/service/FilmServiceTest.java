package com.formation.films.service;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.BDDMockito.given;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.formation.films.domain.dto.FilmCreateRequest;
import com.formation.films.service.exception.FilmNotFoundException;
import com.formation.films.service.exception.TitreDejaExistantException;

@ExtendWith(MockitoExtension.class)
class FilmServiceTest {

    @Mock
    private FilmRepository filmRepository;

    @Mock
    private RealisateurRepository realisateurRepository;

    @Mock
    private FilmMapper filmMapper;

    @InjectMocks
    private FilmService filmService;

    @Test
    void shouldThrowTitreDejaExistantException_whenTitreAlreadyExists() {
        given(filmRepository.existsByTitre("Inception")).willReturn(true);

        FilmCreateRequest req = new FilmCreateRequest("Inception", 2010, 148, "Christopher Nolan");

        assertThatThrownBy(() -> filmService.create(req))
                .isInstanceOf(TitreDejaExistantException.class)
                .hasMessageContaining("Inception");
    }

    @Test
    void shouldThrowFilmNotFoundException_whenFindByIdWithUnknownId() {
        given(filmRepository.findById(999L)).willReturn(Optional.empty());

        assertThatThrownBy(() -> filmService.findById(999L))
                .isInstanceOf(FilmNotFoundException.class)
                .hasMessageContaining("999");
    }

    @Test
    void shouldThrowFilmNotFoundException_whenUpdateWithUnknownId() {
        given(filmRepository.findById(999L)).willReturn(Optional.empty());

        com.formation.films.domain.dto.FilmUpdateRequest req =
                new com.formation.films.domain.dto.FilmUpdateRequest("Dune", 2021, 155, "Villeneuve");

        assertThatThrownBy(() -> filmService.update(999L, req))
                .isInstanceOf(FilmNotFoundException.class)
                .hasMessageContaining("999");
    }

    @Test
    void shouldThrowFilmNotFoundException_whenDeleteWithUnknownId() {
        given(filmRepository.existsById(999L)).willReturn(false);

        assertThatThrownBy(() -> filmService.delete(999L))
                .isInstanceOf(FilmNotFoundException.class)
                .hasMessageContaining("999");
    }
}
