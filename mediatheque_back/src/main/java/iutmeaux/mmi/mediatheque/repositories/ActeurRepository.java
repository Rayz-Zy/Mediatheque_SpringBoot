package iutmeaux.mmi.mediatheque.repositories;

import iutmeaux.mmi.mediatheque.entites.Acteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ActeurRepository extends JpaRepository<Acteur, String> {

    @Query("SELECT a FROM Acteur a JOIN a.films f WHERE f.titre = :titreFilm")
    List<Acteur> findActeursByFilm(@Param("titreFilm") String titreFilm);
}