package org.castello.dao;

import jakarta.persistence.EntityManager;
import org.castello.entities.Role;

/** DAO de l'entité {@link Role}. */
public class RoleDao extends AbstractDao<Role, Integer> {
    // rappel: c'est le constructeur du parent qui initialise les champs hérités em et type
    public RoleDao(EntityManager em){
        super(em, Role.class);
    }
}
