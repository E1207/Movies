package com.formation.films.service;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import com.formation.films.domain.Film;
import com.formation.films.domain.Realisateur;

import org.springframework.data.domain.PageRequest;

@DataJpaTest
class FilmRepositoryTest {

    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private TestEntityManager em;

    private Film persistFilm(String titre) {
        Realisateur r = em.persistAndFlush(new Realisateur("Réalisateur-" + titre));
        return em.persistAndFlush(new Film(titre, 2020, 120, r));
    }

    @Test
    void shouldFindByTitreExistant() {
        persistFilm("Inception");
        assertThat(filmRepository.findByTitre("Inception")).isPresent();
    }

    @Test
    void shouldReturnEmptyForTitreInconnu() {
        assertThat(filmRepository.findByTitre("Titre Totalement Inconnu XYZ")).isEmpty();
    }

    @Test
    void shouldCheckExistsByTitre() {
        persistFilm("Dune");
        assertThat(filmRepository.existsByTitre("Dune")).isTrue();
        assertThat(filmRepository.existsByTitre("Film Inexistant XYZ")).isFalse();
    }

    @Test
    void shouldFindByRealisateurNomContaining() {
        Realisateur nolan = em.persistAndFlush(new Realisateur("Christopher Nolan"));
        em.persistAndFlush(new Film("Inception", 2010, 148, nolan));
        em.persistAndFlush(new Film("Interstellar", 2014, 169, nolan));

        var page = filmRepository.findByRealisateurNomContainingIgnoreCase("nolan", PageRequest.of(0, 10));
        assertThat(page.getTotalElements()).isEqualTo(2);
    }
}
