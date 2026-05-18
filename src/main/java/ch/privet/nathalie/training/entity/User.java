package ch.privet.nathalie.training.entity;
import jakarta.persistence.*;

/**
 *  <p> </p>
 *  <p> </p>
 * Entity-Klasse für Benutzer.
 *
 * <p>
 * Diese Klasse definiert die Struktur
 * der Tabelle "users" in der Datenbank.
 * </p>
 *
 * <p>
 * Jeder Benutzer besitzt persönliche Daten
 * wie Vorname, Nachname, E-Mail und Passwort.
 * </p>
 */

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String firstname;
    private String lastname;
    @Column(unique = true)
    private String email;
    private String password;

    public long getID() {
        return id;
    }

    // firstname
    public String getUsername() {
        return firstname;
    }
    public void setFirstname(String firstname) {this.firstname = firstname;}

    //Lastname
    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastname) {this.lastname = lastname;}

    //Passwort
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {this.password = password;}

    //Email
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {this.email = email;}

}
