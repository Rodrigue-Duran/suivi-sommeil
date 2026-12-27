package com.duran.backend;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface NuitRepository extends JpaRepository<Nuit, Long>{

    List<Nuit> findNuitByUtilisateurOrderByLever(Utilisateur utilisateur);
}
