package com.duran.backend.utilisateur;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
/**
 * 
 * DonneesInscription: « Données d'un utilisateur reçues du front-end ».
 */
public record DonneesInscription(
        @NotBlank(message = "Le pseudo est obligatoire")
        @Size(min = 3, max = 50, message = "Le pseudo doit avoir entre 3 et 50 caractères")
        String pseudo,

        @NotNull(message = "La date de naissance est obligatoire")
        @Past(message = "La date de naissance doit être dans le passé")
        LocalDate dateNaissance,

        @NotBlank(message = "Le mot de passe est obligatoire")
        @Size(min =8, max = 64, message = "Le mot de passe doit avoir entre 8 et 64 caractères")
        String motDePasse){


        @AssertTrue(message = "Le mot de passe est trop long, utilise moins de caractères spéciaux")
        public boolean isMotDePasseCompatibleBcrypt() {
            return motDePasse == null || motDePasse.getBytes(StandardCharsets.UTF_8).length <= 72;
        }
}

