package org.castello;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import org.castello.dto.FilmDto;
import org.castello.entities.Film;
import org.castello.services.IntegrationService;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class IntegrationJson {
    public static void main(String[] args) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        var type = mapper.getTypeFactory().constructCollectionType(List.class, FilmDto.class);
        List<FilmDto> films = mapper.readValue(
                new File("src/main/resources/META-INF/films.json"), type);

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("internet_movie");
        EntityManager em = emf.createEntityManager();

        new IntegrationService(em).importer(films);

        em.close();
        emf.close();

        System.out.println("Nb films lus : " + films.size());
        System.out.println("1er titre : " + films.get(0).getNom());

        FilmDto f = films.get(0);
        System.out.println(f.getPays().getNom());
        System.out.println(f.getLangue());
        System.out.println(f.getRealisateurs().get(0).getIdentite());
        System.out.println(f.getRoles().get(0).getCharacterName());
        System.out.println(f.getRoles().get(0).getActeur().getIdentite());
        System.out.println(f.getRoles().get(0).getActeur().getNaissance().getDateNaissance());
    }
}
