package ch.privet.nathalie.training.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * Globaler Exception Handler.
 * <p>
 * Diese Klasse verarbeitet Fehler, die während der API-Ausführung auftreten.
 * Dadurch werden strukturierte HTTP-Responses zurückgegeben.
 * </p>
 */

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Verarbeitet BadRequestException.
     * HTTP Status: 400 BAD REQUEST
     * @param ex Exception
     * @return Fehlerobjekt
     */
    @ExceptionHandler(BadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleBadRequest(
            BadRequestException ex
    ) {

        Map<String, String> error =
                new HashMap<>();

        error.put("error", ex.getMessage());

        return error;
    }

    /**
     * Verarbeitet UnauthorizedException.
     * HTTP Status: 401 UNAUTHORIZED
     * @param ex Exception
     * @return Fehlerobjekt
     */
    @ExceptionHandler(UnauthorizedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public Map<String, String> handleUnauthorized(
            UnauthorizedException ex
    ) {

        Map<String, String> error =
                new HashMap<>();

        error.put("error", ex.getMessage());

        return error;
    }

    /**
     * Verarbeitet Validierungsfehler.
     * Diese Fehler entstehen, wenn Pflichtfelder fehlen oder ungültige Daten gesendet werden.
     * HTTP Status: 400 BAD REQUEST
     * @param ex Validation Exception
     * @return Liste der Fehler
     */
    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleValidation(
            MethodArgumentNotValidException ex
    ) {

        Map<String, String> errors =
                new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.put(
                                error.getField(),
                                error.getDefaultMessage()
                        ));

        return errors;
    }

}
