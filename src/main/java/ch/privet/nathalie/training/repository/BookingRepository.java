package ch.privet.nathalie.training.repository;

import ch.privet.nathalie.training.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository für Buchungen.
 * <p>
 * Dieses Repository ermöglicht
 * den Zugriff auf Buchungsdaten
 * in der Datenbank.
 * </p>
 *
 * <p>
 * Spring Data JPA erstellt die SQL-Abfragen
 * automatisch anhand der Methodennamen.
 * </p>
 */

public interface BookingRepository
        extends JpaRepository<Booking, Integer> {
    //Prüft ob bereits eine Buchung zum angegebenen Zeitpunkt existiert,um Doppelbuchungen zu verhindern.
    //@param appointmentTime Zeitpunkt der Buchung
    // @return true wenn Termin existiert
    boolean existsByAppointmentTime(LocalDateTime appointmentTime);

    //Gibt alle Buchungen eines Benutzers zurück.
    //@param userId Benutzer-ID
    //@return Liste der Buchungen
   List<Booking> findByUserId(Integer userId);
}
