package org.castello.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** DTO miroir du bloc « lieuTournage » du JSON (ville, état/département, pays). */
@JsonIgnoreProperties(ignoreUnknown = true)
public class LieuTournageDto {
    private String ville;
    private String etatDept;
    private String pays;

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
}
