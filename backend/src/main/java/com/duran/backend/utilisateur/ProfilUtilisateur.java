package com.duran.backend.utilisateur;

import java.time.LocalDate;

/**
 * 
 * ProfilUtilisateur: C'est le format des donnée que le backend envoit au frontend
 */
public record ProfilUtilisateur(Long id, String pseudo, LocalDate dateNaissance) {
}
