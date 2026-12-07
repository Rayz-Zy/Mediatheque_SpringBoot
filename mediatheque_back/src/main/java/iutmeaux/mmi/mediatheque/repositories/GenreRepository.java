package iutmeaux.mmi.mediatheque.repositories;

import iutmeaux.mmi.mediatheque.entites.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GenreRepository extends JpaRepository<Genre, String> {
}