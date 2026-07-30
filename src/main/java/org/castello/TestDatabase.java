package org.castello;

import org.castello.entities.Film;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class TestDatabase {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("internet_movie");
        EntityManager em = emf.createEntityManager();

        TypedQuery<Film> query2 = em.createQuery("select f from Film f",
                Film.class);
        List<Film> films = query2.getResultList();

        for (Film f : films) System.out.println(f);

        em.close();
        emf.close();
    }
}
