package org.castello.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "LIEU_NAISSANCE")
public class LieuNaissance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ID;
    private String lieu;

    @OneToMany(mappedBy = "lieuNaissance")
    private List<Personne> personnes = new ArrayList<>();

    public LieuNaissance() {
    }

    public int getID() {
        return ID;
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
}
