package org.castello.dao;

import jakarta.persistence.EntityManager;
import org.castello.entities.LieuTournage;

/** DAO de l'entité {@link LieuTournage}. */
public class LieuTournageDao extends AbstractDao<LieuTournage, Integer> {
    public LieuTournageDao(EntityManager em){
        // rappel: c'est le constructeur du parent qui initialise les champs hérités em et type
        super(em, LieuTournage.class);
    }
}
