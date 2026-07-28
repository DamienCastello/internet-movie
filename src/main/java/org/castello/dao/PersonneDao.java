package org.castello.dao;

import jakarta.persistence.EntityManager;
import org.castello.entities.Personne;

public class PersonneDao extends AbstractDao<Personne, String> {
    public PersonneDao(EntityManager em){
        // rappel: c'est le constructeur du parent qui initialise les champs hérités em et type
        super(em, Personne.class);
    }
}
