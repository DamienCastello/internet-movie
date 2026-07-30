package org.castello.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/** Entité de référence : une langue, unique par son nom. */
@Entity
@Table(name = "LANGUE")
public class Langue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;

    @OneToMany(mappedBy = "langue")
    private List<Film> films = new ArrayList<>();

    public Langue() {
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Film> getFilms() {
        return films;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
    }

    @Override
    public String toString() {
        return "Langue{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                '}';
    }
}
