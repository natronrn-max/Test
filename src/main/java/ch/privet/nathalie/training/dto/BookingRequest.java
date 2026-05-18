package ch.privet.nathalie.training.dto;
/**
<p>Autohr: <p>
<p>DATUM: <p>
 * Repository für Benutzerzugriffe.
 * <p>
 * Dieses Repository ermöglicht
 * den Zugriff auf die Benutzerdaten
 * in der Datenbank.
 * </p>
 * <p>
 * Spring Data JPA erstellt die SQL-Abfragen
 * automatisch.
 * </p>
*/
public class BookingRequest {

    // ID des Benutzers.
    private Integer userId;
    //Datum und Uhrzeit des gewünschten Termins.
    private String appointmentTime;

    // Getter und Setter
    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }
}
