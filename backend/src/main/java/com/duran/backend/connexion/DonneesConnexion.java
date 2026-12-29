package com.duran.backend.connexion;

import jakarta.validation.constraints.NotBlank;

public record DonneesConnexion(
        @NotBlank(message = "Le pseudo est obligatoire")
        String pseudo,

        @NotBlank(message = "Le mot de passe est obligatoire")
        String motDePasse) {
}