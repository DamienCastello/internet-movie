package org.castello.dao;

import jakarta.persistence.EntityManager;
import org.castello.entities.Genre;

/** DAO de l'entité {@link Genre}. */
public class GenreDao extends AbstractDao<Genre, Integer> {
    public GenreDao(EntityManager em){
        // rappel: c'est le constructeur du parent qui initialise les champs hérités em et type
        super(em, Genre.class);
    }
}
