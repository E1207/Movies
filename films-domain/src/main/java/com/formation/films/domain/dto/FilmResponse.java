package com.formation.films.domain.dto;

/**
 * DTO de réponse — représentation publique d'un film.
 */
public record FilmResponse(
        Long    id,
        String  titre,
        Integer annee,
        Integer dureeMinutes,
        String  realisateurNom
) {}
