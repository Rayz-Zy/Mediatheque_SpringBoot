package iutmeaux.mmi.mediatheque.repositories;

import iutmeaux.mmi.mediatheque.dto.RealisateurOscars;
import iutmeaux.mmi.mediatheque.entites.Realisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface RealisateurRepository extends JpaRepository<Realisateur, Long> {

    // Somme des Oscars des films de chaque réalisateur, on garde le(s) plus élevé(s)
    @Query("""
            SELECT new iutmeaux.mmi.mediatheque.dto.RealisateurOscars(r.id, r.prenom, r.nom, SUM(f.nombreOscars))
            FROM Realisateur r JOIN r.films f
            GROUP BY r.id, r.prenom, r.nom
            HAVING SUM(f.nombreOscars) >= ALL (
                SELECT SUM(f2.nombreOscars) FROM Realisateur r2 JOIN r2.films f2 GROUP BY r2.id
            )
            """)
    List<RealisateurOscars> findRealisateurPlusOscarise();
}
