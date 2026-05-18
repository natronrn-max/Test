package ch.privet.nathalie.training.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * <p>Autohr: <p>
 * <p>DATUM: <p>
 * DTO für Registrierungsanfragen.
 *
 * <p>
 * Diese Klasse enthält die Daten,die ein Benutzer bei der Registrierung an die API sendet.
 * Zusätzlich werden Validierungen definiert, damit Pflichtfelder serverseitig überprüft werden können.
 * </p>
 */

public class RegisterRequest {

    //Vorname des Benutzers.
    //Das Feld darf nicht leer sein.
    @NotBlank(message = "Vorname ist erforderlich")
    private String firstname;

    //Nachname des Benutzers.
    //Das Feld darf nicht leer sein.
    @NotBlank(message = "Nachname ist erforderlich")
    private String lastname;

    //E-Mail-Adresse des Benutzers.
    //Das Feld darf nicht leer sein. Pflichtfeld/gültiges Format wird geprüft.
    @Email(message = "Ungültige E-Mail")
    @NotBlank(message = "E-Mail ist erforderlich")
    private String email;

    //Passwort des Benutzers.
    //Das Feld darf nicht leer sein.
    @NotBlank(message = "Passwort ist erforderlich")
    private String password;

    // Getter und Setter
    //Firstname
    public String getFirstname() {
        return firstname;
    }
    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    //Lastname
    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    //Lastname
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }


}
