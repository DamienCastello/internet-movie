package org.castello.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/** Entité de référence : un lieu de naissance, unique par son libellé. */
@Entity
@Table(name = "LIEU_NAISSANCE")
public class LieuNaissance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String lieu;

    @OneToMany(mappedBy = "lieuNaissance")
    private List<Personne> personnes = new ArrayList<>();

    public LieuNaissance() {
    }

    public int getId() {
        return id;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public List<Personne> getPersonnes() {
        return personnes;
    }

    public void setPersonnes(List<Personne> personnes) {
        this.personnes = personnes;
    }

    @Override
    public String toString() {
        return "LieuNaissance{" +
                "id=" + id +
                ", lieu='" + lieu + '\'' +
                '}';
    }
}
