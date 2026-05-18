package ch.privet.nathalie.training.dto;

/**
 * <p>Autohr: <p>
 * <p>DATUM: <p>
 * DTO für Login-Anfragen.
 *
 * <p>
 * Diese Klasse enthält die Login-Daten,
 * die vom Benutzer an die API gesendet werden.
 * </p>
 */
public class LoginRequest {

    //E-Mail-Adresse des Benutzers.
    private String email;
    //Passwort des Benutzers.
    private String password;

    // Getter und Setter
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
