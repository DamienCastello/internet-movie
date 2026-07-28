package org.castello.dao;

import jakarta.persistence.EntityManager;
import org.castello.entities.Film;

public class FilmDao extends AbstractDao<Film, String> {
    public FilmDao(EntityManager em){
        // rappel: c'est le constructeur du parent qui initialise les champs hérités em et type
        super(em, Film.class);
    }
}
