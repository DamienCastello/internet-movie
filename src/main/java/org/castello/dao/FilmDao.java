package org.castello.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.castello.entities.Film;

import java.util.List;

/** DAO de l'entité {@link Film} : CRUD hérité + requêtes de recherche du menu. */
public class FilmDao extends AbstractDao<Film, String> {
    public FilmDao(EntityManager em){
        // rappel: c'est le constructeur du parent qui initialise les champs hérités em et type
        super(em, Film.class);
    }

    /**
     * Retourne la filmographie d'un acteur (films où il tient un rôle).
     * @param actor le nom (identité) de l'acteur
     * @return la liste des films correspondants
     */
    public List<Film> findByActor(String actor){

        TypedQuery<Film> query = em.createQuery(
                "SELECT DISTINCT f FROM Film f " +
                "JOIN f.roles r JOIN r.personne p " +
                "WHERE p.identite = :actor",
                Film.class);

        query.setParameter("actor", actor);

        return query.getResultList();
    }

    /**
     * Retourne les films sortis entre deux années (bornes incluses).
     * @param min l'année de début
     * @param max l'année de fin
     * @return la liste des films de l'intervalle
     */
    public List<Film> findByDateRange(String min, String max){
        TypedQuery<Film> query = em.createQuery(
                "SELECT f FROM Film f " +
                "WHERE f.anneeSortie " +
                "BETWEEN :min AND :max",
                Film.class);

        query.setParameter("min", min);
        query.setParameter("max", max);

        return query.getResultList();
    }

    /**
     * Retourne les films communs à deux acteurs (films où les deux tiennent un rôle).
     * @param actor      le nom du premier acteur
     * @param otherActor le nom du second acteur
     * @return la liste des films communs
     */
    public List<Film> findCommonByActors(String actor, String otherActor){
        TypedQuery<Film> query = em.createQuery(
                "SELECT DISTINCT f FROM Film f " +
                "JOIN f.roles r1 JOIN r1.personne p1 " +
                "JOIN f.roles r2 JOIN r2.personne p2 " +
                "WHERE p1.identite = :actor AND p2.identite = :otherActor",
                Film.class);

        query.setParameter("actor", actor);
        query.setParameter("otherActor", otherActor);

        return query.getResultList();
    }

    /**
     * Retourne les films sortis entre deux années et ayant un acteur donné au casting.
     * @param actor le nom de l'acteur
     * @param min   l'année de début
     * @param max   l'année de fin
     * @return la liste des films correspondants
     */
    public List<Film> findFilmsByActorAndDateRange(String actor, String min, String max){
        TypedQuery<Film> query = em.createQuery(
                "SELECT DISTINCT f FROM Film f " +
                "JOIN f.roles r JOIN r.personne p " +
                "WHERE p.identite = :actor AND f.anneeSortie BETWEEN :min AND :max",
                Film.class);

        query.setParameter("actor", actor);
        query.setParameter("min", min);
        query.setParameter("max", max);

        return query.getResultList();
    }
}
