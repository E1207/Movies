package com.formation.films.service;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.formation.films.domain.Realisateur;

public interface RealisateurRepository extends JpaRepository<Realisateur, Long> {

    Optional<Realisateur> findByNom(String nom);
}
