package ch.privet.nathalie.training.security;

import org.springframework.stereotype.Service;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import java.security.Key;
import java.util.Date;

/**
 * Service zur Verwaltung von JWT-Tokens.
 *
 * <p>
 * Dieser Service erstellt und überprüft
 * JWT-Tokens für die Authentifizierung.
 * </p>
 *
 * <p>
 * JWT steht für JSON Web Token
 * und ermöglicht eine zustandslose
 * Authentifizierung.
 * </p>
 *
 * <p>
 * Nach erfolgreichem Login erhält
 * der Benutzer ein Token,
 * welches bei weiteren Requests
 * verwendet wird.
 * </p>
 */

@Service
public class JwtService {

    /**
     * Geheimer Schlüssel für die Signierung
     * des JWT-Tokens.
     */
    private final String SECRET =
            "meinSuperGeheimerJwtSchluessel123456789";

    //Schlüsselobjekt für die JWT-Signierung.
    private final Key key =
            Keys.hmacShaKeyFor(SECRET.getBytes());

    /**
     * Erstellt ein neues JWT-Token.
     * <p>
     * Das Token enthält:
     * </p>
     * <ul>
     *     <li>E-Mail des Benutzers</li>
     *     <li>Erstellungsdatum</li>
     *     <li>Ablaufdatum</li>
     * </ul>
     * @param email E-Mail des Benutzers
     * @return JWT-Token als String
     */
    public String generateToken(String email) {

        return Jwts.builder()
                // Benutzer identifizieren
                .setSubject(email)
                // Zeitpunkt der Erstellung
                .setIssuedAt(new Date())
                // Token Ablaufzeit
                .setExpiration(
                        new Date(System.currentTimeMillis()
                                + 1000 * 60 * 60)
                )
                // Token signieren
                .signWith(key)
                // Token erzeugen
                .compact();
    }

    /**
     * Überprüft ein JWT-Token.
     *
     * <p>
     * Das Token wird analysiert
     * und die gespeicherten Daten
     * werden ausgelesen.
     * </p>
     *
     * @param token JWT-Token
     * @return E-Mail aus dem Token
     */

    public String validateToken(String token) {

        Claims claims =
                Jwts.parserBuilder()
                        // Schlüssel setzen
                        .setSigningKey(key)
                        // Parser erstellen
                        .build()
                        // Token analysieren
                        .parseClaimsJws(token)
                        // Daten auslesen
                        .getBody();

        // Benutzer E-Mail zurückgeben
        return claims.getSubject();
    }
}
