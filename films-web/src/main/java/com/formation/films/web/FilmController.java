package com.formation.films.web;

import java.net.URI;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.formation.films.domain.dto.FilmCreateRequest;
import com.formation.films.domain.dto.FilmResponse;
import com.formation.films.domain.dto.FilmUpdateRequest;
import com.formation.films.service.FilmService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/films")
public class FilmController {

    private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    /** POST /api/films → 201 Created + Location header */
    @PostMapping
    public ResponseEntity<FilmResponse> create(@Valid @RequestBody FilmCreateRequest request) {
        FilmResponse response = filmService.create(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    /** GET /api/films → 200 + Page<FilmResponse> */
    @GetMapping
    public Page<FilmResponse> findAll(Pageable pageable) {
        return filmService.findAll(pageable);
    }

    /** GET /api/films/{id} → 200 + FilmResponse */
    @GetMapping("/{id}")
    public FilmResponse findById(@PathVariable("id") Long id) {
        return filmService.findById(id);
    }

    /** PUT /api/films/{id} → 200 + FilmResponse mis à jour */
    @PutMapping("/{id}")
    public FilmResponse update(@PathVariable("id") Long id,
                               @Valid @RequestBody FilmUpdateRequest request) {
        return filmService.update(id, request);
    }

    /** DELETE /api/films/{id} → 204 No Content */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        filmService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
