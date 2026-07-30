package org.castello.services;

import jakarta.persistence.EntityManager;
import org.castello.dao.*;
import org.castello.dto.FilmDto;
import org.castello.dto.LieuTournageDto;
import org.castello.dto.PersonneDto;
import org.castello.dto.RoleDto;
import org.castello.entities.*;
import org.castello.utils.DateParser;
import org.castello.utils.StringNormalizer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service d'intégration : importe la liste des {@link FilmDto} (issus du JSON) en base.
 * <p>Toute l'insertion se déroule dans une seule transaction. Les entités de référence
 * (genres, langues, pays, lieux, personnes) sont dédupliquées à la volée via des caches
 * mémoire, selon le principe « find-or-create ».</p>
 */
public class IntegrationService {
    private final EntityManager em;
    private final GenreDao genreDao;
    private final LangueDao langueDao;
    private final PaysDao paysDao;
    private final PersonneDao personneDao;
    private final LieuNaissanceDao lieuNaissanceDao;
    private final LieuTournageDao lieuTournageDao;
    private final FilmDao filmDao;
    private final RoleDao roleDao;

    // pour éviter la duplication
    private final Map<String, Genre> genreCache = new HashMap<>();
    private final Map<String, Langue> langueCache = new HashMap<>();
    private final Map<String, Pays> paysCache = new HashMap<>();
    private final Map<String, LieuTournage> lieuTournageCache = new HashMap<>();
    private final Map<String, Personne> personneCache = new HashMap<>();
    private final Map<String, LieuNaissance> lieuNaissanceCache = new HashMap<>();
    private final Map<String, Film> filmCache = new HashMap<>();

    public IntegrationService(EntityManager em) {
        this.em = em;
        this.genreDao = new GenreDao(em);
        this.langueDao = new LangueDao(em);
        this.paysDao = new PaysDao(em);
        this.personneDao = new PersonneDao(em);
        this.lieuNaissanceDao = new LieuNaissanceDao(em);
        this.lieuTournageDao = new LieuTournageDao(em);
        this.roleDao = new RoleDao(em);
        this.filmDao = new FilmDao(em);
    }

    /**
     * Importe tous les films en base, dans une transaction unique (rollback en cas d'erreur).
     * @param films la liste des films à intégrer
     */
    public void importer(List<FilmDto> films) {
        em.getTransaction().begin();
        try {
            for (FilmDto dto : films) {
                if (dto.getGenres() != null) {
                    for (String nom : dto.getGenres()) {
                        findOrCreateGenre(nom);
                    }
                }

                if (dto.getLangue() != null) {
                    findOrCreateLangue(dto.getLangue());
                }

                if (dto.getPays() != null) {
                    findOrCreatePays(dto.getPays().getNom());
                }

                if (dto.getLieuTournage() != null) {
                    findOrCreateLieuTournage(dto.getLieuTournage());
                }

                if (dto.getRealisateurs() != null)
                    for (PersonneDto r : dto.getRealisateurs()) {
                        findOrCreatePersonne(r);
                    }

                if (dto.getCastingPrincipal() != null)
                    for (PersonneDto a : dto.getCastingPrincipal()) {
                        findOrCreatePersonne(a);
                    }

                if (dto.getRoles() != null) {
                    for (RoleDto role : dto.getRoles()) {
                        if (role.getActeur() != null) findOrCreatePersonne(role.getActeur());
                    }
                }
                findOrCreateFilm(dto);
            }
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    private Genre findOrCreateGenre(String nom) {
        Genre g = genreCache.get(nom);
        if (g == null) {                 // pas encore vu → on crée
            g = new Genre();
            g.setNom(nom);

            genreDao.save(g);
            genreCache.put(nom, g);
        }
        return g;                        // déjà vu → on réutilise
    }

    private Langue findOrCreateLangue(String nom) {
        Langue l = langueCache.get(nom);
        if (l == null) {                 // pas encore vu → on crée
            l = new Langue();
            l.setNom(nom);

            langueDao.save(l);
            langueCache.put(nom, l);
        }
        return l;                        // déjà vu → on réutilise
    }

    private Pays findOrCreatePays(String nom){
        Pays p = paysCache.get(nom);
        if (p == null) {
            p = new Pays();
            p.setNom(nom);

            paysDao.save(p);
            paysCache.put(nom, p);
        }
        return p;
    }

    private LieuTournage findOrCreateLieuTournage(LieuTournageDto dto){
        String cle = dto.getVille() + "|" + dto.getEtatDept() + "|" + dto.getPays();
        LieuTournage l = lieuTournageCache.get(cle);
        if (l == null) {
            l = new LieuTournage();
            l.setVille(dto.getVille());
            l.setEtatDept(dto.getEtatDept());
            l.setPays(dto.getPays());

            lieuTournageDao.save(l);
            lieuTournageCache.put(cle, l);
        }
        return l;
    }

    private Personne findOrCreatePersonne(PersonneDto dto){
        Personne p = personneCache.get(dto.getId());
        if (p == null) {
            p = new Personne();
            p.setId(dto.getId());
            p.setIdentite(dto.getIdentite());

            if (dto.getNaissance() != null) {
                p.setDateNaissance(new DateParser().parseDate(dto.getNaissance().getDateNaissance()));

                String lieu = dto.getNaissance().getLieuNaissance();
                if (lieu != null && !lieu.isBlank()) {
                    p.setLieuNaissance(findOrCreateLieuNaissance(lieu)); // on rattache
                }
            }

            personneDao.save(p);
            personneCache.put(dto.getId(), p);
        }
        return p;
    }

    private LieuNaissance findOrCreateLieuNaissance(String lieuBrut) {
        String cle = new StringNormalizer().normaliser(lieuBrut); // ← clé « à la MySQL »
        LieuNaissance l = lieuNaissanceCache.get(cle);
        if (l == null) {
            l = new LieuNaissance();
            l.setLieu(lieuBrut.trim()); // on stocke une valeur lisible
            lieuNaissanceDao.save(l);
            lieuNaissanceCache.put(cle, l);
        }
        return l;
    }

    private Film findOrCreateFilm(FilmDto dto) {
        Film f = filmCache.get(dto.getId());
        if (f == null) {
            f = new Film();
            f.setId(dto.getId());
            f.setNom(dto.getNom());
            f.setPlot(dto.getPlot());

            String annee = dto.getAnneeSortie().trim();
            f.setAnneeSortie(Integer.parseInt(annee.substring(0, 4)));

            if (dto.getRating() != null && !dto.getRating().isBlank())
                f.setRating(Double.parseDouble(dto.getRating().replace(",", ".")));
            if (dto.getPays() != null)
                f.setPays(findOrCreatePays(dto.getPays().getNom()));
            if (dto.getLangue() != null)
                f.setLangue(findOrCreateLangue(dto.getLangue()));
            if (dto.getLieuTournage() != null)
                f.setLieuTournage(findOrCreateLieuTournage(dto.getLieuTournage()));

            for (PersonneDto r : dto.getRealisateurs())
                f.getRealisateurs().add(findOrCreatePersonne(r));
            for (String nom : dto.getGenres())
                f.getGenres().add(findOrCreateGenre(nom));

            filmDao.save(f);
            filmCache.put(f.getId(), f);

            // seulement à la 1re création, jamais deux fois
            if (dto.getRoles() != null) {
                for (RoleDto role : dto.getRoles()) createRole(role, dto);
            }
        }
        return f;
    }

    private Role createRole(RoleDto dto, FilmDto filmDto){
        Role r = new Role();
        r.setNom(dto.getCharacterName());
        r.setPersonne(findOrCreatePersonne(dto.getActeur()));
        r.setFilm(findOrCreateFilm(filmDto));
        boolean principal = filmDto.getCastingPrincipal().stream()
                .anyMatch(a -> a.getId().equals(dto.getActeur().getId()));
        r.setPrincipal(principal);

        roleDao.save(r);
        return r;
    }
}