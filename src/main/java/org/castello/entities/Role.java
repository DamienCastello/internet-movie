package org.castello.entities;

import jakarta.persistence.*;

/**
 * Entité-association entre un {@link Film} et une {@link Personne} : le personnage joué
 * ({@code nom}) et l'appartenance au casting principal ({@code principal}).
 */
@Entity
@Table(name = "ROLE")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;
    private Boolean principal;

    @ManyToOne
    @JoinColumn(name = "Film_id")
    private Film film;

    @ManyToOne
    @JoinColumn(name = "Personne_id")
    private Personne personne;

    public Role() {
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

    public Boolean getPrincipal() {
        return principal;
    }

    public void setPrincipal(Boolean principal) {
        this.principal = principal;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public Personne getPersonne() {
        return personne;
    }

    public void setPersonne(Personne personne) {
        this.personne = personne;
    }

    @Override
    public String toString() {
        return "Role{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", principal=" + principal +
                ", film=" + film +
                ", personne=" + personne +
                '}';
    }
}
