package com.duran.backend;

import java.time.LocalDate;

public record ProfilUtilisateur(Long id, String pseudo, LocalDate dateNaissance) {
}
