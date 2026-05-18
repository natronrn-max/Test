package ch.privet.nathalie.training.exception;

/**
 * Exception für nicht autorisierte Zugriffe.
 *
 * <p>
 * Diese Exception wird verwendet,
 * wenn Login-Daten ungültig sind
 * oder ein Benutzer
 * nicht authentifiziert ist.
 * </p>
 */

public class UnauthorizedException extends RuntimeException {
    //Konstruktor der Exception.
    //@param message Fehlermeldung
    public UnauthorizedException(String message) {
        super(message);
    }

}
