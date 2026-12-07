package iutmeaux.mmi.mediatheque;

import iutmeaux.mmi.mediatheque.entites.*;
import iutmeaux.mmi.mediatheque.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private FilmRepository filmRepository;
    @Autowired private GenreRepository genreRepository;
    @Autowired private RealisateurRepository realisateurRepository;
    @Autowired private ActeurRepository acteurRepository;
    @Autowired private MediathequeRepository mediathequeRepository;

    @Override
    public void run(String... args) {
        if (filmRepository.count() > 0) {
            return;
        }

        Genre sf = new Genre();
        sf.setCode("SF");
        sf.setLibelle("Science-Fiction");

        Genre drame = new Genre();
        drame.setCode("DRM");
        drame.setLibelle("Drame");

        Genre comedie = new Genre();
        comedie.setCode("COM");
        comedie.setLibelle("Comédie");
        genreRepository.saveAll(List.of(sf, drame, comedie));

        Realisateur nolan = new Realisateur();
        nolan.setNom("Nolan");
        nolan.setPrenom("Christopher");
        nolan.setNationalite("Britannique");
        nolan.setEmail("c.nolan@cinema.com");
        nolan.setNombreFilmsRealises(12);

        Realisateur nakache = new Realisateur();
        nakache.setNom("Nakache");
        nakache.setPrenom("Olivier");
        nakache.setNationalite("Française");
        nakache.setEmail("o.nakache@cinema.fr");
        nakache.setNombreFilmsRealises(8);

        Realisateur toledano = new Realisateur();
        toledano.setNom("Toledano");
        toledano.setPrenom("Éric");
        toledano.setNationalite("Française");
        toledano.setEmail("e.toledano@cinema.fr");
        toledano.setNombreFilmsRealises(8);

        realisateurRepository.saveAll(List.of(nolan, nakache, toledano));

        Acteur dicaprio = new Acteur();
        dicaprio.setCode("ACT01");
        dicaprio.setNom("DiCaprio");
        dicaprio.setPrenom("Leonardo");
        dicaprio.setAge(51);
        dicaprio.setGenre("Homme");
        dicaprio.setNationalite("Américaine");
        dicaprio.setAdresseMail("leo@hollywood.com");
        dicaprio.setMaisonEdition("Appian Way");

        Acteur sy = new Acteur();
        sy.setCode("ACT02");
        sy.setNom("Sy");
        sy.setPrenom("Omar");
        sy.setAge(48);
        sy.setGenre("Homme");
        sy.setNationalite("Française");
        sy.setAdresseMail("omar.sy@cinema.fr");
        sy.setMaisonEdition("Korokoro");

        Acteur murphy = new Acteur();
        murphy.setCode("ACT03");
        murphy.setNom("Murphy");
        murphy.setPrenom("Cillian");
        murphy.setAge(50);
        murphy.setGenre("Homme");
        murphy.setNationalite("Irlandaise");
        murphy.setAdresseMail("c.murphy@cinema.ie");
        murphy.setMaisonEdition("Big Things Films");

        acteurRepository.saveAll(List.of(dicaprio, sy, murphy));

        Film inception = new Film();
        inception.setTitre("Inception");
        inception.setAnneeSortie(2010);
        inception.setLongueur(148);
        inception.setNationalite("Américaine");
        inception.setNombreOscars(4);
        inception.setGenres(List.of(sf));
        inception.setRealisateurs(List.of(nolan));
        inception.setActeurs(List.of(dicaprio, murphy));

        Film oppenheimer = new Film();
        oppenheimer.setTitre("Oppenheimer");
        oppenheimer.setAnneeSortie(2023);
        oppenheimer.setLongueur(180);
        oppenheimer.setNationalite("Américaine");
        oppenheimer.setNombreOscars(7);
        oppenheimer.setGenres(List.of(drame));
        oppenheimer.setRealisateurs(List.of(nolan));
        oppenheimer.setActeurs(List.of(murphy));

        Film intouchables = new Film();
        intouchables.setTitre("Intouchables");
        intouchables.setAnneeSortie(2011);
        intouchables.setLongueur(112);
        intouchables.setNationalite("Française");
        intouchables.setNombreOscars(0);
        intouchables.setGenres(List.of(comedie, drame));
        intouchables.setRealisateurs(List.of(nakache, toledano));
        intouchables.setActeurs(List.of(sy));

        filmRepository.saveAll(List.of(inception, oppenheimer, intouchables));

        Mediatheque meaux = new Mediatheque();
        meaux.setNom("Meaux");
        meaux.setFilms(List.of(inception, oppenheimer, intouchables));

        Mediatheque lognes = new Mediatheque();
        lognes.setNom("Lognes");
        lognes.setFilms(List.of(intouchables));

        mediathequeRepository.saveAll(List.of(meaux, lognes));
    }
}