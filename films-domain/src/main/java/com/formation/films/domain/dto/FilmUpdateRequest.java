package com.formation.films.domain.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO de mise à jour d'un film.
 */
public record FilmUpdateRequest(

        @NotBlank(message = "Le titre ne doit pas être vide")
        @Size(max = 300, message = "Le titre ne doit pas dépasser 300 caractères")
        String titre,

        @NotNull(message = "L'année est obligatoire")
        @Min(value = 1888, message = "L'année doit être >= 1888")
        @Max(value = 2100, message = "L'année doit être <= 2100")
        Integer annee,

        @NotNull(message = "La durée est obligatoire")
        @Min(value = 1, message = "La durée doit être > 0")
        Integer dureeMinutes,

        @NotBlank(message = "Le nom du réalisateur ne doit pas être vide")
        @Size(max = 200, message = "Le nom du réalisateur ne doit pas dépasser 200 caractères")
        String realisateurNom
) {}
