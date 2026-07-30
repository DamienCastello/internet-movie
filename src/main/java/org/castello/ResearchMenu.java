package org.castello;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.castello.dao.*;
import org.castello.entities.Film;
import org.castello.entities.Personne;

import java.util.List;
import java.util.Scanner;

/** Application console : menu interactif de recherche dans la base de films (Tâche 4). */
public class ResearchMenu {
    /**
     * Affiche le menu et exécute la recherche choisie par l'utilisateur jusqu'à ce qu'il quitte.
     * @param args non utilisé
     */
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("internet_movie");
        EntityManager em = emf.createEntityManager();

        PersonneDao personneDao = new PersonneDao(em);
        FilmDao filmDao = new FilmDao(em);

        boolean endOfDisplay = false;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenue dans le service internet movie !");
        while(!endOfDisplay){
            System.out.println("Choisir une option:");
            System.out.println("1: Filmographie d’un acteur donné");
            System.out.println("2: Casting d’un film donné");
            System.out.println("3: Films sortis entre 2 années données");
            System.out.println("4: Films communs à 2 acteurs/actrices donnés");
            System.out.println("5: Acteurs communs à 2 films donnés");
            System.out.println("6: Films sortis entre 2 années données et qui ont un acteur/actrice donné au\n" +
                    "casting");
            System.out.println("7: Quitter");
            int choixMenu = scanner.nextInt();
            scanner.nextLine(); // pour supprimer le \n lorsqu'on appui sur entrer pour faire le choix menu

            if(choixMenu == 1) {
                System.out.println("Pour quel acteur ?");
                String choixActeur = scanner.nextLine();

                List<Film> filmsByActor = filmDao.findByActor(choixActeur);

                System.out.println("\n Filmographie de " + choixActeur);

                for (Film film : filmsByActor) {
                    System.out.println(film);
                }
            }
            else if(choixMenu == 2) {
                System.out.println("Pour quel film ?");
                String choixFilm = scanner.nextLine();

                List<Personne> casting = personneDao.findByCasting(choixFilm);

                System.out.println("\n Casting du film " + choixFilm);

                for (Personne actor : casting) {
                    System.out.println(actor);
                }
            } else if (choixMenu == 3) {
                System.out.println("Pour quelle année de début ?");
                String choixAnneeMin = scanner.nextLine();

                System.out.println("Pour quelle année de fin ?");
                String choixAnneeMax = scanner.nextLine();

                List<Film> filmsByDateRange = filmDao.findByDateRange(choixAnneeMin, choixAnneeMax);

                System.out.println("\n Films sortis entre " + choixAnneeMin + " et " + choixAnneeMax + ":");

                for (Film film : filmsByDateRange) {
                    System.out.println(film);
                }
            } else if (choixMenu == 4) {
                System.out.println("Pour quel acteur ?");
                String choixActeur = scanner.nextLine();

                System.out.println("Pour quel autre acteur ?");
                String choixAutreActeur = scanner.nextLine();

                List<Film> filmsCommonByActors = filmDao.findCommonByActors(choixActeur, choixAutreActeur);

                System.out.println("\n Films communs entre " + choixActeur + " et " + choixAutreActeur + ":");

                for (Film film : filmsCommonByActors) {
                    System.out.println(film);
                }
            } else if (choixMenu == 5) {
                System.out.println("Pour quel film ?");
                String choixFilm = scanner.nextLine();

                System.out.println("Pour quel autre film ?");
                String choixAutreFilm = scanner.nextLine();

                List<Personne> actorsCommonByFilms = personneDao.findActorsCommonByFilms(choixFilm, choixAutreFilm);

                System.out.println("\n Acteurs communs pour les films " + choixFilm + " et " + choixAutreFilm + ":");

                for (Personne actor : actorsCommonByFilms) {
                    System.out.println(actor);
                }
            } else if (choixMenu == 6) {
                System.out.println("Pour quelle année de début ?");
                String choixAnneeMin = scanner.nextLine();

                System.out.println("Pour quelle année de fin ?");
                String choixAnneeMax = scanner.nextLine();

                System.out.println("Pour quel acteur au casting ?");
                String choixActeur = scanner.nextLine();

                List<Film> filmsByActorAndDateRange = filmDao.findFilmsByActorAndDateRange(choixActeur, choixAnneeMin, choixAnneeMax);

                System.out.println("\n Films avec " + choixActeur + " au casting et sortis entre " + choixAnneeMin + " et " + choixAnneeMax + ":");

                for (Film film : filmsByActorAndDateRange) {
                    System.out.println(film);
                }
            } else if (choixMenu == 7) {
                endOfDisplay = true;
                System.out.println("Fermeture du menu.");
            } else {
                System.out.println("Choisissez une option du menu !");
            }
        }

    }
}
