package com.duran.backend.connexion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;

@Configuration
public class SecuriteConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean       // renvoit une liste de consignes de securite qui seront utilisé par le vigile(SpringSecurity)
    public SecurityFilterChain filtres(HttpSecurity http) throws Exception { // A chaque requete recu spring Security lira la requete et verifiera que la requete respecte les consignes si oui elle laisse la requete arriver aux controllers, sinon elle renvoit un STATUS unautorized 
        return http
                // Ne pas oublier de réactiver la protection CSRF avec React
                .csrf(csrf -> csrf.disable())
                // Pas de session créée pour retenir la page demandée sans connexion
                .requestCache(cache -> cache.disable())
                .authorizeHttpRequests(regles -> regles
                        .requestMatchers(HttpMethod.POST, "/api/utilisateurs", "/api/connexion").permitAll()    // les routes d'inscription et de connection sont ouverts à tous 
                        .requestMatchers("/error").permitAll()      // la route d'erreur est et doit être ouvert à tout le monde 
                        .anyRequest().authenticated())              // toutes les routes restantes necessite dêtre connecté
                .exceptionHandling(erreurs -> erreurs               // sinon une reponse http de status non autorise est renvoyé
                        .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
                .build();
    }

    @Bean
    public SecurityContextRepository vestiaire() {
        return new HttpSessionSecurityContextRepository();
    }


    /**
     * Comment Spring trouve ta méthode ? Presque comme tu le dis, mais il l'appelle une seule fois, au démarrage :
     *Au démarrage, Spring lit tes classes et voit @Configuration sur SecuriteConfig.
     *Il appelle tes méthodes @Bean et garde les objets qu'elles fabriquent.
     *Ta méthode filtres fabrique un objet SecurityFilterChain : la liste de consignes du vigile.
     *Spring Security, le vigile, cherche un objet de ce type. Le nom de ta méthode ne compte pas.
     *Ensuite, à chaque requête, il applique ces consignes avant ton controller.
     */

    // pourquoi desactiver la protection CSRF
    // CSRF : un autre site pourrait envoyer une requête avec le cookie de l'utilisateur.
    // La protection exige un jeton que le front-end devra envoyer.
    // Désactivée tant que le front-end n'existe pas.
    // Afaire : la réactiver avec React, avant la mise en ligne
}