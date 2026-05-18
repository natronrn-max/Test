package ch.privet.nathalie.training.controller;
import ch.privet.nathalie.training.dto.LoginRequest;
import ch.privet.nathalie.training.dto.RegisterRequest;
import ch.privet.nathalie.training.entity.User;
import ch.privet.nathalie.training.exception.BadRequestException;
import ch.privet.nathalie.training.exception.UnauthorizedException;
import ch.privet.nathalie.training.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import ch.privet.nathalie.training.security.JwtService;
/**
 *  <p>Autohr: <p>
 *  <p>DATUM: <p>
 *
 *  <p>Controller für die Authentifizierung. <p/>
 *
 * <p>Dieser Controller verarbeitet die Registrierung von Benutzern über REST-Endpunkte.
 * Die Daten werden über JSON empfangen und in der lokalen MySQL-Datenbank gespeichert.
 * HINWEIS: Ich werden noch eine datenbank in dem code pakage machen so das es keine
 * external, zugrif machen muss und zum zugreifen auf der DB keine password braucht. <p/>
 *
 */


@RestController
@RequestMapping("/auth")
public class AuthController {

    // Repository für Datenbankzugriffe auf Benutzer.
    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();
    private final JwtService jwtService;

    /**
     * Konstruktor für den AuthController.
     * @param repo Repository für Benutzerdaten
     */

    public AuthController(UserRepository repo, JwtService jwtService) {
        this.repo = repo;
        this.jwtService = jwtService;
    }

    /**
     * Registriert einen neuen Benutzer.
     *
     * <p> Der Endpunkt empfängt Benutzerdaten
     * über einen JSON-Request.<p>
     * <p>Anschliessend wird ein neuer Benutzer erstellt
     * und in der Datenbank gespeichert.
     * </p>
     * @param request Registrierungsdaten des Benutzers
     * @return Erfolgsnachricht nach Speicherung
     *
     * Registriert einen neuen Benutzer.
     * <p>
     * Vor dem Speichern werden:
     * </p>
     * <ul>
     *     <li>Pflichtfelder geprüft</li>
     *     <li>E-Mail überprüft</li>
     *     <li>Passwort verschlüsselt</li>
     * </ul>
     * @param request Registrierungsdaten
     * @return Erfolgsmeldung
     */
    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest request) {
        // Prüfen ob E-Mail bereits existiert
        if (repo.findByEmail(request.getEmail()) != null) {
            throw new BadRequestException(
                    "E-Mail existiert bereits!"
            );
        }

        // Neuer Benutzer wird erstellt
        User user = new User();

        // Vorname setzen
        user.setFirstname(request.getFirstname());

        // Nachname setzen
        user.setLastname(request.getLastname());

        // E-Mail setzen
        user.setEmail(request.getEmail());

        // Passwort setzen
        user.setPassword(
                encoder.encode(request.getPassword())
        );

        // Benutzer in Datenbank speichern
        repo.save(user);

        // Erfolgsmeldung zurückgeben
        return "User erfolgreich registriert!";
    }

    /**
     * Führt den Login eines Benutzers aus.
     *
     * <p>
     * Der Benutzer wird anhand der E-Mail
     * gesucht.
     * </p>
     *
     * <p>
     * Anschliessend wird das Passwort
     * mit BCrypt überprüft.
     * </p>
     *
     * @param request Login-Daten
     * @return Login-Resultat
     */
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        // Benutzer anhand E-Mail suchen
        User user = repo.findByEmail(request.getEmail());

        // Prüfen ob Benutzer existiert
        if (user == null) {
            return "Benutzer nicht gefunden!";
        }

        boolean passwordCorrect =
                encoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        // Prüfen ob Passwort korrekt ist
        if (!passwordCorrect) {
            throw new UnauthorizedException(
                    "Falsches Passwort!"
            );
        }

        // Login erfolgreich
        return jwtService.generateToken(user.getEmail());

    }

}