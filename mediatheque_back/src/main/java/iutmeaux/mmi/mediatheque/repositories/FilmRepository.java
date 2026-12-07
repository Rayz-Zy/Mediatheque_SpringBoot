package iutmeaux.mmi.mediatheque.repositories;

import iutmeaux.mmi.mediatheque.entites.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Long> {

    @Query("SELECT f FROM Film f JOIN f.mediatheques m WHERE m.nom = :nomMediatheque")
    List<Film> findFilmsByMediatheque(@Param("nomMediatheque") String nomMediatheque);

    @Query("SELECT f FROM Film f JOIN f.genres g WHERE g.libelle = :libelleGenre")
    List<Film> findFilmsByGenre(@Param("libelleGenre") String libelleGenre);

    @Query("SELECT f FROM Film f JOIN f.realisateurs r WHERE r.nom = :nomRealisateur")
    List<Film> findFilmsByRealisateur(@Param("nomRealisateur") String nomRealisateur);

    @Query("SELECT f FROM Film f WHERE SIZE(f.realisateurs) > 1")
    List<Film> findFilmsMultiRealisateurs();

    @Query("SELECT f FROM Film f ORDER BY f.nombreOscars DESC")
    List<Film> findFilmsPlusOscarises();
}