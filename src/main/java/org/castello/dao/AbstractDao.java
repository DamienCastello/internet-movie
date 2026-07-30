package org.castello.dao;

import jakarta.persistence.EntityManager;

import java.util.List;

/**
 * DAO générique fournissant les opérations CRUD de base communes à toutes les entités.
 * @param <T>  le type de l'entité gérée
 * @param <ID> le type de sa clé primaire
 */
public abstract class AbstractDao<T, ID> {
    // rappel: protected pour y accéder dans les sous-classes uniquement
    protected final EntityManager em;
    private final Class<T> type;

    protected AbstractDao(EntityManager em, Class<T> type) {
        this.em = em;
        this.type = type;
    }

    /**
     * Persiste une nouvelle entité.
     * @param entity l'entité à enregistrer
     * @return l'entité enregistrée
     */
    public T save(T entity)      { em.persist(entity); return entity; }

    /**
     * Recherche une entité par sa clé primaire.
     * @param id la clé primaire
     * @return l'entité trouvée, ou {@code null} si aucune
     */
    public T findById(ID id)     { return em.find(type, id); }

    /**
     * Retourne toutes les entités de ce type.
     * @return la liste (éventuellement vide) de toutes les entités
     */
    public List<T> findAll() {
        return em.createQuery("SELECT e FROM " + type.getSimpleName() + " e", type)
                .getResultList();
    }
}