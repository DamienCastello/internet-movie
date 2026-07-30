package org.castello.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** DTO miroir du bloc « pays » du JSON (on ne conserve que le nom). */
@JsonIgnoreProperties(ignoreUnknown = true)   // on ignore "url"
public class PaysDto {
    private String nom;

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
}
