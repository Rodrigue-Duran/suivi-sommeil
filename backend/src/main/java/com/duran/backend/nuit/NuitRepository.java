package com.duran.backend.nuit;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duran.backend.utilisateur.Utilisateur;

public interface NuitRepository extends JpaRepository<Nuit, Long>{

    List<Nuit> findNuitByUtilisateurOrderByLever(Utilisateur utilisateur);

    boolean existsByUtilisateurAndLeverGreaterThanEqualAndLeverLessThan(
            Utilisateur utilisateur, LocalDateTime debut, LocalDateTime fin);
    
    Optional<Nuit> findByIdAndUtilisateurId(Long idNuit, Long idUtilisateur);

    boolean existsByUtilisateurAndLeverGreaterThanEqualAndLeverLessThanAndIdNot(
        Utilisateur utilisateur, LocalDateTime debut, LocalDateTime fin, Long idNuit);
}
