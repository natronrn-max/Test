package ch.privet.nathalie.training.config;

//import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Sicherheitskonfiguration der Anwendung.
 *
 * <p>
 * Diese Klasse definiert:
 * </p>
 *
 * <ul>
 *     <li>Geschützte Endpunkte</li>
 *     <li>Freigegebene Endpunkte</li>
 *     <li>CSRF-Konfiguration</li>
 * </ul>
 *
 * <p>
 * Die Authentifizierungs-Endpunkte
 * bleiben öffentlich zugänglich.
 * </p>
 */
@Configuration
public class SecurityConfig {

    /**
     * Konfiguriert die Sicherheitsregeln.
     *
     * <p>
     * Folgende Regeln werden definiert:
     * </p>
     *
     * <ul>
     *     <li>/auth/** ist öffentlich</li>
     *     <li>Alle anderen Endpunkte
     *         benötigen Authentifizierung</li>
     * </ul>
     *
     * @param http HttpSecurity Konfiguration
     * @return konfigurierte SecurityFilterChain
     * @throws Exception Fehler bei Konfiguration
     */
    //@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {
        http
                // CSRF deaktivieren
                .csrf(csrf -> csrf.disable())
                // Endpunkte konfigurieren
                .authorizeHttpRequests(auth -> auth
                        // Öffentliche Endpunkte
                        .requestMatchers("/auth/**").permitAll()
                        // Geschützte Endpunkte
                        .anyRequest().authenticated()
                )
                // Standard Login deaktivieren
                .formLogin(form -> form.disable());


        return http.build();
    }

}



