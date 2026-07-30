package org.castello.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/** Entité de référence : un lieu de tournage (ville, état/département, pays). */
@Entity
@Table(name = "LIEU_TOURNAGE")
public class LieuTournage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String ville;
    @Column(name = "etat_dept")
    private String etatDept;
    private String pays;

    @OneToMany(mappedBy = "lieuTournage")
    private List<Film> films = new ArrayList<>();

    public LieuTournage() {
    }

    public int getId() {
        return id;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getEtatDept() {
        return etatDept;
    }

    public void setEtatDept(String etatDept) {
        this.etatDept = etatDept;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public List<Film> getFilms() {
        return films;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
    }

    @Override
    public String toString() {
        return "LieuTournage{" +
                "id=" + id +
                ", ville='" + ville + '\'' +
                ", etatDept='" + etatDept + '\'' +
                ", pays='" + pays + '\'' +
                ", films=" + films +
                '}';
    }
}
