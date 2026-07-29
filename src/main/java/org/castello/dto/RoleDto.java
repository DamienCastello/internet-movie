package org.castello.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RoleDto {
    private String characterName;
    private PersonneDto acteur;

    public String getCharacterName() {
        return characterName;
    }

    public void setCharacterName(String characterName) {
        this.characterName = characterName;
    }

    public PersonneDto getActeur() {
        return acteur;
    }

    public void setActeur(PersonneDto acteur) {
        this.acteur = acteur;
    }
}
