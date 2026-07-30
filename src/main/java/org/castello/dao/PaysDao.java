package org.castello.dao;

import jakarta.persistence.EntityManager;
import org.castello.entities.Pays;

/** DAO de l'entité {@link Pays}. */
public class PaysDao extends AbstractDao<Pays, Integer> {
    public PaysDao(EntityManager em){
        // rappel: c'est le constructeur du parent qui initialise les champs hérités em et type
        super(em, Pays.class);
    }
}
