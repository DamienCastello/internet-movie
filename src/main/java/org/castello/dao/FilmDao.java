package org.castello.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.castello.entities.Film;

import java.util.List;

public class FilmDao extends AbstractDao<Film, String> {
    public FilmDao(EntityManager em){
        // rappel: c'est le constructeur du parent qui initialise les champs hérités em et type
        super(em, Film.class);
    }

    public List<Film> findByActor(String actor){

        TypedQuery<Film> query = em.createQuery(
                "SELECT DISTINCT f FROM Film f " +
                "JOIN f.roles r JOIN r.personne p " +
                "WHERE p.identite = :actor",
                Film.class);

        query.setParameter("actor", actor);

        return query.getResultList();
    }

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
