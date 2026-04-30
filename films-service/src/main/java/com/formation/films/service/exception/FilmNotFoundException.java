package com.formation.films.service.exception;

public class FilmNotFoundException extends RuntimeException {

    public FilmNotFoundException(Long id) {
        super("Film non trouvé avec l'id : " + id);
    }

    public FilmNotFoundException(String titre) {
        super("Film non trouvé avec le titre : " + titre);
    }
}
