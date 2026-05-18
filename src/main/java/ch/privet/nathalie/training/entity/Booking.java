package ch.privet.nathalie.training.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Entity-Klasse für Buchungen.
 *
 * <p>
 * Diese Klasse definiert die Struktur
 * der Buchungstabelle in der Datenbank.
 * </p>
 *
 * <p>
 * Eine Buchung enthält:
 * </p>
 *
 * <ul>
 *     <li>Datum und Uhrzeit</li>
 *     <li>Status der Buchung</li>
 *     <li>Zugehörigen Benutzer</li>
 * </ul>
 *
 * <p>
 * Ein Benutzer kann mehrere Buchungen besitzen.
 * </p>
 */

@Entity
public class Booking {

    //Primärschlüssel der Buchung.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    //Datum und Uhrzeit des Termins.
    private LocalDateTime appointmentTime;
    //Status der Buchung.
    private  String status;

    /**
     * Zugehöriger Benutzer.
     * Mehrere Buchungen können
     * einem Benutzer gehören.
     */
    //Viele Buchungen können zu EINEM User gehören.
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Getter und Setter
    public Integer getId() {
        return id;
    }

    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalDateTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
