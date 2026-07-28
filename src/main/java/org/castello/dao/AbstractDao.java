package org.castello.dao;

import jakarta.persistence.EntityManager;

import java.util.List;

public abstract class AbstractDao<T, ID> {
    // rappel: protected pour y accéder dans les sous-classes uniquement
    protected final EntityManager em;
    private final Class<T> type;

    protected AbstractDao(EntityManager em, Class<T> type) {
        this.em = em;
        this.type = type;
    }

    public T save(T entity)      { em.persist(entity); return entity; }
    public T findById(ID id)     { return em.find(type, id); }
    public List<T> findAll() {
        return em.createQuery("SELECT e FROM " + type.getSimpleName() + " e", type)
                .getResultList();
    }
}