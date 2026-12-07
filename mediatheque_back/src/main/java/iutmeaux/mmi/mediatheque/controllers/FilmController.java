package iutmeaux.mmi.mediatheque.controllers;

import iutmeaux.mmi.mediatheque.dto.RealisateurOscars;
import iutmeaux.mmi.mediatheque.entites.*;
import iutmeaux.mmi.mediatheque.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class FilmController {

    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private ActeurRepository acteurRepository;

    @Autowired
    private RealisateurRepository realisateurRepository;

    @Autowired
    private GenreRepository genreRepository;

    @Autowired
    private MediathequeRepository mediathequeRepository;

    @GetMapping("/films")
    public List<Film> getAllFilms() {
        return filmRepository.findAll();
    }

    @PostMapping("/films")
    public Film createFilm(@RequestBody Film film) {
        return filmRepository.save(film);
    }

    @GetMapping("/mediatheques")
    public List<Mediatheque> getAllMediatheques() {
        return mediathequeRepository.findAll();
    }

    @GetMapping("/genres")
    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    @GetMapping("/realisateurs")
    public List<Realisateur> getAllRealisateurs() {
        return realisateurRepository.findAll();
    }

    @GetMapping("/acteurs")
    public List<Acteur> getAllActeurs() {
        return acteurRepository.findAll();
    }

    @GetMapping("/films/mediatheque/{nom}")
    public List<Film> getFilmsByMediatheque(@PathVariable String nom) {
        return filmRepository.findFilmsByMediatheque(nom);
    }

    @GetMapping("/films/genre/{libelle}")
    public List<Film> getFilmsByGenre(@PathVariable String libelle) {
        return filmRepository.findFilmsByGenre(libelle);
    }

    @GetMapping("/films/realisateur/{nom}")
    public List<Film> getFilmsByRealisateur(@PathVariable String nom) {
        return filmRepository.findFilmsByRealisateur(nom);
    }

    @GetMapping("/films/multi-realisateurs")
    public List<Film> getFilmsMultiRealisateurs() {
        return filmRepository.findFilmsMultiRealisateurs();
    }

    @GetMapping("/films/oscars")
    public List<Film> getFilmsPlusOscarises() {
        return filmRepository.findFilmsPlusOscarises();
    }

    @GetMapping("/films/{titre}/acteurs")
    public List<Acteur> getActeursByFilm(@PathVariable String titre) {
        return acteurRepository.findActeursByFilm(titre);
    }

    @GetMapping("/realisateurs/top")
    public List<RealisateurOscars> getTopRealisateur() {
        return realisateurRepository.findRealisateurPlusOscarise();
    }
}
