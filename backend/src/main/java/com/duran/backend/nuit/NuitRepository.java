package com.duran.backend.nuit;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duran.backend.utilisateur.Utilisateur;

public interface NuitRepository extends JpaRepository<Nuit, Long>{

    List<Nuit> findNuitByUtilisateurOrderByLever(Utilisateur utilisateur);

    boolean existsByUtilisateurAndLeverGreaterThanEqualAndLeverLessThan(
            Utilisateur utilisateur, LocalDateTime debut, LocalDateTime fin);
}
