package org.castello.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.castello.entities.Film;
import org.castello.entities.Personne;

import java.util.List;

/** DAO de l'entité {@link Personne} : CRUD hérité + requêtes de recherche du menu. */
public class PersonneDao extends AbstractDao<Personne, String> {
    public PersonneDao(EntityManager em){
        // rappel: c'est le constructeur du parent qui initialise les champs hérités em et type
        super(em, Personne.class);
    }

    /**
     * Retourne le casting principal d'un film.
     * @param film le titre du film
     * @return la liste des acteurs du casting principal
     */
    public List<Personne> findByCasting(String film) {
        TypedQuery<Personne> query = em.createQuery(
                "SELECT DISTINCT p FROM Personne p " +
                "JOIN p.roles r JOIN r.film f " +
                "WHERE f.nom = :film AND r.principal = true",
                Personne.class);

        query.setParameter("film", film);

        return query.getResultList();
    }

    /**
     * Retourne les acteurs communs à deux films.
     * @param film      le titre du premier film
     * @param otherFilm le titre du second film
     * @return la liste des acteurs présents dans les deux films
     */
    public List<Personne> findActorsCommonByFilms(String film, String otherFilm){
        TypedQuery<Personne> query = em.createQuery(
                "SELECT DISTINCT p FROM Personne p " +
                "JOIN p.roles r1 JOIN r1.film f1 " +
                "JOIN p.roles r2 JOIN r2.film f2 " +
                "WHERE f1.nom = :film AND f2.nom = :otherFilm",
                Personne.class);

        query.setParameter("film", film);
        query.setParameter("otherFilm", otherFilm);

        return query.getResultList();
    }
}
