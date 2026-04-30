package com.formation.films.service;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Point d'entrée Spring Boot minimal pour les tests du module films-service.
 * Permet à @DataJpaTest de trouver une @SpringBootConfiguration.
 */
@SpringBootApplication
@EntityScan("com.formation.films.domain")
@EnableJpaRepositories("com.formation.films.service")
class TestConfig {
}
