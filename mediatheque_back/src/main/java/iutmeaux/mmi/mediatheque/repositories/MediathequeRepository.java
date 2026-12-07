package iutmeaux.mmi.mediatheque.repositories;

import iutmeaux.mmi.mediatheque.entites.Mediatheque;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MediathequeRepository extends JpaRepository<Mediatheque, Long> {
}