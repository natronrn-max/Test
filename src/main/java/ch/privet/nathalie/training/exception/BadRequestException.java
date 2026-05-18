package ch.privet.nathalie.training.exception;

/**
 * Exception für fehlerhafte Anfragen.
 * <p>
 * Diese Exception wird verwendet,
 * wenn ungültige Daten
 * an die API gesendet werden.
 * </p>
 * <p>
 * Beispiele:
 * </p>
 * <ul>
 *     <li>E-Mail existiert bereits</li>
 *     <li>Termin bereits vergeben</li>
 *     <li>Ungültige Eingaben</li>
 * </ul>
 */

public class BadRequestException extends RuntimeException {
    //Konstruktor der Exception.
    //@param message Fehlermeldung
    public BadRequestException(String message)
    {
        super(message);
    }
}
