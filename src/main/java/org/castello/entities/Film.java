package org.castello.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "FILM")
public class Film {
    @Id
    private String ID;
    private String nom;
    private Double rating;
    private String plot;
    @Column(name = "annee_sortie")
    private int anneeSortie;

    @OneToMany(mappedBy = "film")
    private List<Role> roles = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "Lieu_tournage_id")
    private LieuTournage lieuTournage;

    @ManyToOne
    @JoinColumn(name = "Pays_id")
    private Pays pays;

    @ManyToOne
    @JoinColumn(name = "Langue_id")
    private Langue langue;

    @ManyToMany
    @JoinTable(
            name = "FILM_REALISATEUR",
            joinColumns = @JoinColumn(name = "Film_id"),
            inverseJoinColumns = @JoinColumn(name = "Personne_id")
    )
    private List<Personne> realisateurs = new ArrayList<>();

    @ManyToMany
    @JoinTable(
            name = "GENRE_FILM",
            joinColumns = @JoinColumn(name = "Film_id"),
            inverseJoinColumns = @JoinColumn(name = "Genre_id")
    )
    private List<Genre> genres = new ArrayList<>();



    public Film() {
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getPlot() {
        return plot;
    }

    public void setPlot(String plot) {
        this.plot = plot;
    }

    public int getAnneeSortie() {
        return anneeSortie;
    }

    public void setAnneeSortie(int anneeSortie) {
        this.anneeSortie = anneeSortie;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }

    public LieuTournage getLieuTournage() {
        return lieuTournage;
    }

    public void setLieuTournage(LieuTournage lieuTournage) {
        this.lieuTournage = lieuTournage;
    }

    public Pays getPays() {
        return pays;
    }

    public void setPays(Pays pays) {
        this.pays = pays;
    }

    public Langue getLangue() {
        return langue;
    }

    public void setLangue(Langue langue) {
        this.langue = langue;
    }

    public List<Personne> getRealisateurs() {
        return realisateurs;
    }

    public void setRealisateurs(List<Personne> realisateurs) {
        this.realisateurs = realisateurs;
    }

    public List<Genre> getGenres() {
        return genres;
    }

    public void setGenres(List<Genre> genres) {
        this.genres = genres;
    }

    @Override
    public String toString() {
        return "Film{" +
                "ID='" + ID + '\'' +
                ", nom='" + nom + '\'' +
                ", rating=" + rating +
                ", plot='" + plot + '\'' +
                ", anneeSortie=" + anneeSortie +
                ", roles=" + roles +
                ", lieuTournage=" + lieuTournage +
                ", pays=" + pays +
                ", langue=" + langue +
                ", realisateurs=" + realisateurs +
                ", genres=" + genres +
                '}';
    }
}
