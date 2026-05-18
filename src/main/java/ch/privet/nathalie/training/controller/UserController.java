package ch.privet.nathalie.training.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
/**
 * Controller für geschützte Endpunkte.
 *
 * <p>
 * Dieser Controller enthält Endpunkte,
 * die nur mit gültigem JWT-Token
 * erreichbar sind.
 * </p>
 */

@RestController
public class UserController {
    /**
     * Geschützter Profil-Endpunkt.
     *
     * <p>
     * Dieser Endpoint kann nur
     * von authentifizierten Benutzern
     * aufgerufen werden.
     * </p>
     *
     * @return Profilinformation
     */
    @GetMapping("/profile")
    public String profile() {

        return "Geschützter Endpoint!";
    }
}
