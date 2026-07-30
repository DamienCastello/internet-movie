package org.castello.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * Représentation « miroir » d'un film du fichier JSON, remplie par Jackson lors du parsing.
 * <p>Les valeurs sont conservées telles quelles (types bruts, ex. {@code rating} et
 * {@code anneeSortie} en {@code String}) ; la conversion vers les vrais types se fait
 * ensuite lors du mapping vers les entités.</p>
 */
@JsonIgnoreProperties(ignoreUnknown = true)   // réglage: ignore les clés inconnues
public class FilmDto {

    private String id;              // noms de champs EXACTEMENT comme les clés JSON
    private String nom;
    private String rating;          // String (à cause de "8,7")
    private String plot;
    private String anneeSortie;
    private String langue;          // String aussi
    private List<String> genres;
    private PaysDto pays;           // pays est un objet (il contient nom ET url) → il faut un sous-DTO PaysDto pays
    private LieuTournageDto lieuTournage;
    private List<PersonneDto> realisateurs;
    private List<PersonneDto> castingPrincipal;
    private List<RoleDto> roles;

    public FilmDto() {}           //  constructeur vide obligatoire

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getRating() { return rating; }
    public void setRating(String rating) { this.rating = rating; }

    public String getPlot() { return plot; }
    public void setPlot(String plot) { this.plot = plot; }

    public String getAnneeSortie() { return anneeSortie; }
    public void setAnneeSortie(String anneeSortie) { this.anneeSortie = anneeSortie; }

    public String getLangue() {
        return langue;
    }

    public void setLangue(String langue) {
        this.langue = langue;
    }

    public List<String> getGenres() {
        return genres;
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    public PaysDto getPays() {
        return pays;
    }

    public void setPays(PaysDto pays) {
        this.pays = pays;
    }

    public LieuTournageDto getLieuTournage() {
        return lieuTournage;
    }

    public void setLieuTournage(LieuTournageDto lieuTournage) {
        this.lieuTournage = lieuTournage;
    }

    public List<PersonneDto> getRealisateurs() {
        return realisateurs;
    }

    public void setRealisateurs(List<PersonneDto> realisateurs) {
        this.realisateurs = realisateurs;
    }

    public List<PersonneDto> getCastingPrincipal() {
        return castingPrincipal;
    }

    public void setCastingPrincipal(List<PersonneDto> castingPrincipal) {
        this.castingPrincipal = castingPrincipal;
    }

    public List<RoleDto> getRoles() {
        return roles;
    }

    public void setRoles(List<RoleDto> roles) {
        this.roles = roles;
    }
}