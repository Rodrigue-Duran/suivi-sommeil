package com.duran.backend;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

public class MotDePasseTest {

    @Test
    void unMotDePasseEstDifferentDeSaVersionHache(){
        String motDePasse = "secret123";
        PasswordEncoder encodeurDeMotDePasse = new SecuriteConfig().passwordEncoder();

        String versionHache = encodeurDeMotDePasse.encode(motDePasse);

        assertNotEquals(motDePasse, versionHache);
    }

    @Test
    void leBonMotDePasseEstReconnuEtLeMauvaisRefuse() {
        String bonMotDePasse = "secret123";
        String mauvaisMotDePasse = "secret321";

        PasswordEncoder encodeurDeMotDePasse = new SecuriteConfig().passwordEncoder();
        String versionHachee = encodeurDeMotDePasse.encode(bonMotDePasse);

        assertTrue(encodeurDeMotDePasse.matches(bonMotDePasse, versionHachee));
        assertFalse(encodeurDeMotDePasse.matches(mauvaisMotDePasse, versionHachee));
    }
}
