package org.castello.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "FILM")
public class Film {
    @Id
    private String id;
    private String nom;
    private Double rating;
    private String plot;
    @Column(name = "annee_sortie")
    private int anneeSortie;

    public Film() {
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public double getRating() {
        return rating;
    }

    public int getAnneeSortie() {
        return anneeSortie;
    }

    public String getPlot() {
        return plot;
    }
}
