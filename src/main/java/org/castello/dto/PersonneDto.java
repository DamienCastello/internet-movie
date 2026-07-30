package org.castello.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** DTO miroir d'une personne du JSON (acteur ou réalisateur) : identifiant, nom et naissance. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PersonneDto {
    private String id;
    private String identite;
    private String url;
    private NaissanceDto naissance;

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

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public NaissanceDto getNaissance() {
        return naissance;
    }

    public void setNaissance(NaissanceDto naissance) {
        this.naissance = naissance;
    }
}
