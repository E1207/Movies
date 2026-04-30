package com.formation.films.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FilmTest {

    @Test
    void shouldCreateFilmWithRealisateur() {
        Realisateur realisateur = new Realisateur("Christopher Nolan");
        Film film = new Film("Inception", 2010, 148, realisateur);

        assertThat(film.getTitre()).isEqualTo("Inception");
        assertThat(film.getAnnee()).isEqualTo(2010);
        assertThat(film.getDureeMinutes()).isEqualTo(148);
        assertThat(film.getRealisateur()).isNotNull();
        assertThat(film.getRealisateur().getNom()).isEqualTo("Christopher Nolan");
    }

    @Test
    void shouldCreateRealisateurWithNom() {
        Realisateur realisateur = new Realisateur("Denis Villeneuve");

        assertThat(realisateur.getNom()).isEqualTo("Denis Villeneuve");
        assertThat(realisateur.getId()).isNull();
    }

    @Test
    void shouldUpdateFilmFields() {
        Realisateur r1 = new Realisateur("Nolan");
        Realisateur r2 = new Realisateur("Villeneuve");
        Film film = new Film("Inception", 2010, 148, r1);

        film.setTitre("Dune");
        film.setAnnee(2021);
        film.setDureeMinutes(155);
        film.setRealisateur(r2);

        assertThat(film.getTitre()).isEqualTo("Dune");
        assertThat(film.getAnnee()).isEqualTo(2021);
        assertThat(film.getDureeMinutes()).isEqualTo(155);
        assertThat(film.getRealisateur().getNom()).isEqualTo("Villeneuve");
    }
}
