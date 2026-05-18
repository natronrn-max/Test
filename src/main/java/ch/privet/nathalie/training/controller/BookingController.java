package ch.privet.nathalie.training.controller;

import ch.privet.nathalie.training.dto.BookingRequest;
import ch.privet.nathalie.training.entity.Booking;
import ch.privet.nathalie.training.entity.User;
import ch.privet.nathalie.training.exception.BadRequestException;
import ch.privet.nathalie.training.repository.BookingRepository;
import ch.privet.nathalie.training.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Controller für Terminbuchungen.
 * <p>
 * Dieser Controller verarbeitet:
 * </p>
 *
 * <ul>
 *     <li>Erstellung von Buchungen</li>
 *     <li>Abruf aller Buchungen</li>
 *     <li>Abruf einzelner Buchungen</li>
 * </ul>
 *
 * <p>
 * Die Kommunikation erfolgt über REST-Endpunkte im JSON-Format.
 * </p>
*/
@RestController
@RequestMapping("/bookings")
public class BookingController {

    //Repository für Buchungen.
    private final BookingRepository bookingRepo;
    //Repository für Benutzer.
    private final UserRepository userRepo;

    //Konstruktor für den BookingController.
    //@param bookingRepo Repository für Buchungen
    //@param userRepo Repository für Benutzer
    public BookingController(
            BookingRepository bookingRepo,
            UserRepository userRepo
    ) {
        this.bookingRepo = bookingRepo;
        this.userRepo = userRepo;
    }

    /**
     * Erstellt eine neue Buchung.
     * <p>
     * Vor dem Speichern wird geprüft:
     * </p>
     * <ul>
     *     <li>Ob der Termin bereits existiert</li>
     *     <li>Ob der Benutzer existiert</li>
     * </ul>
     * Dadurch werden Doppelbuchungen verhindert.
     * @param request Buchungsdaten
     * @return Erfolgsmeldung
     */
    @PostMapping
    public String createBooking(
            @RequestBody BookingRequest request
    ) {
        // Datum und Zeit umwandeln
        LocalDateTime time =
                LocalDateTime.parse(
                        request.getAppointmentTime()
                );

        // Prüfen ob Termin bereits existiert
        boolean exists =
                bookingRepo.existsByAppointmentTime(time);

        // Doppelbuchung verhindern
        if (exists) {
            throw new BadRequestException(
                    "Termin bereits vergeben!"
            );
        }

        // Benutzer suchen
        User user =
                userRepo.findById(request.getUserId())
                        .orElse(null);

        // Prüfen ob Benutzer existiert
        if (user == null) {
            return "Benutzer nicht gefunden!";
        }

        // Neue Buchung erstellen
        Booking booking = new Booking();
        // Termin setzen
        booking.setAppointmentTime(time);
        // Status setzen
        booking.setStatus("CREATED");
        // Benutzer setzen
        booking.setUser(user);
        // Buchung speichern
        bookingRepo.save(booking);

        // Erfolgsmeldung zurückgeben
        return "Termin erstellt!";
    }

    //Gibt alle Buchungen zurück.
    //@return Liste aller Buchungen
    @GetMapping
    public List<Booking> getBookings() {

        return bookingRepo.findAll();
    }

    //Gibt eine einzelne Buchung zurück.
    //@param id ID der Buchung
    //@return Buchung oder null
    @GetMapping("/{id}")
    public Booking getBookingById(
            @PathVariable Integer id
    ) {

        return bookingRepo.findById(id)
                .orElse(null);
    }

}
