package com.formation.films.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "realisateur",
       uniqueConstraints = @UniqueConstraint(columnNames = "nom"))
public class Realisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false, unique = true, length = 200)
    private String nom;

    /** Constructeur protégé requis par JPA */
    protected Realisateur() {}

    public Realisateur(String nom) {
        this.nom = nom;
    }

    public Long getId()        { return id; }
    public String getNom()     { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Realisateur r)) return false;
        return id != null && id.equals(r.id);
    }

    @Override
    public int hashCode() { return getClass().hashCode(); }

    @Override
    public String toString() {
        return "Realisateur{id=" + id + ", nom='" + nom + "'}";
    }
}
