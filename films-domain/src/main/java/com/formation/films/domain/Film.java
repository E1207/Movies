package com.formation.films.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "film",
       uniqueConstraints = @UniqueConstraint(columnNames = "titre"))
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titre", nullable = false, unique = true, length = 300)
    private String titre;

    @Column(name = "annee", nullable = false)
    private Integer annee;

    @Column(name = "duree_minutes", nullable = false)
    private Integer dureeMinutes;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "realisateur_id", nullable = false)
    private Realisateur realisateur;

    /** Constructeur protégé requis par JPA */
    protected Film() {}

    public Film(String titre, Integer annee, Integer dureeMinutes, Realisateur realisateur) {
        this.titre         = titre;
        this.annee         = annee;
        this.dureeMinutes  = dureeMinutes;
        this.realisateur   = realisateur;
    }

    public Long getId()                          { return id; }
    public String getTitre()                     { return titre; }
    public void setTitre(String titre)           { this.titre = titre; }
    public Integer getAnnee()                    { return annee; }
    public void setAnnee(Integer annee)          { this.annee = annee; }
    public Integer getDureeMinutes()             { return dureeMinutes; }
    public void setDureeMinutes(Integer d)       { this.dureeMinutes = d; }
    public Realisateur getRealisateur()          { return realisateur; }
    public void setRealisateur(Realisateur r)    { this.realisateur = r; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Film film)) return false;
        return id != null && id.equals(film.id);
    }

    @Override
    public int hashCode() { return getClass().hashCode(); }

    @Override
    public String toString() {
        return "Film{id=" + id + ", titre='" + titre + "', annee=" + annee + "}";
    }
}
