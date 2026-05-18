package ch.privet.nathalie.training.repository;

import ch.privet.nathalie.training.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 * Repository für Benutzerzugriffe.
 *
 * <p> Dieses Repository ermöglicht
 * den Zugriff auf die Benutzerdaten
 * in der Datenbank.
 * </p>
 * <p> Spring Data JPA erstellt die SQL-Abfragen
 * automatisch.
 * </p>
 */


public interface UserRepository extends JpaRepository<User, Integer> {
    User findByEmail(String email);
}
