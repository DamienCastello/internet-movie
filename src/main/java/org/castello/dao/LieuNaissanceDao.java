package org.castello.dao;

import jakarta.persistence.EntityManager;
import org.castello.entities.LieuNaissance;

/** DAO de l'entité {@link LieuNaissance}. */
public class LieuNaissanceDao extends AbstractDao<LieuNaissance, Integer> {
    public LieuNaissanceDao(EntityManager em){
        // rappel: c'est le constructeur du parent qui initialise les champs hérités em et type
        super(em, LieuNaissance.class);
    }
}
