package org.castello.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant une personne (acteur et/ou réalisateur, non distingués par héritage).
 * Clé primaire : l'identifiant IMDB ({@code nm...}).
 */
@Entity
@Table(name = "PERSONNE")
public class Personne {
    @Id
    private String id;
    private String identite;
    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    @ManyToMany(mappedBy = "realisateurs")
    private List<Film> films = new ArrayList<>();

    @OneToMany(mappedBy = "personne")
    private List<Role> roles = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "Lieu_naissance_id")
    private LieuNaissance lieuNaissance;

    public Personne() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdentite() {
        return identite;
    }

    public void setIdentite(String identite) {
        this.identite = identite;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public List<Film> getFilms() {
        return films;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }

    public LieuNaissance getLieuNaissance() {
        return lieuNaissance;
    }

    public void setLieuNaissance(LieuNaissance lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }

    @Override
    public String toString() {
        return "Personne{" +
                "id='" + id + '\'' +
                ", identite='" + identite + '\'' +
                ", dateNaissance=" + dateNaissance +
                ", lieuNaissance=" + lieuNaissance +
                '}';
    }
}
