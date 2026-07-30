package org.castello.dao;

import jakarta.persistence.EntityManager;
import org.castello.entities.Langue;

/** DAO de l'entité {@link Langue}. */
public class LangueDao extends AbstractDao<Langue, Integer> {
    public LangueDao(EntityManager em){
        // rappel: c'est le constructeur du parent qui initialise les champs hérités em et type
        super(em, Langue.class);
    }
}
