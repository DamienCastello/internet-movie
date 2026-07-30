package org.castello.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** DTO miroir du bloc « naissance » du JSON (date et lieu, au format texte brut). */
@JsonIgnoreProperties(ignoreUnknown = true)
public class NaissanceDto {
    private String dateNaissance;   // String brut : "March 15 1954 "
    private String lieuNaissance;

    public String getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(String dateNaissance) { this.dateNaissance = dateNaissance; }
    public String getLieuNaissance() { return lieuNaissance; }
    public void setLieuNaissance(String lieuNaissance) { this.lieuNaissance = lieuNaissance; }
}