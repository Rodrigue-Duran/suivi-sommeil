package com.duran.backend.nuit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;

import com.duran.backend.utilisateur.Utilisateur;
import com.duran.backend.utilisateur.UtilisateurRepository;

@SpringBootTest
@Transactional  // pour annuler les insertions faites dans la base de données apres les tests
class NuitRepositoryTest {

    @Autowired
    private UtilisateurRepository utilisateurs;

    @Autowired
    private NuitRepository nuits;
    

    @Test
    void enregistreEtRetrouveUneNuit() {
        Utilisateur testeur = utilisateurs.save(
                new Utilisateur("testeur", LocalDate.of(2000, 1, 1), "hache"));
        nuits.save(new Nuit(testeur,
                LocalDateTime.of(2026, 12, 21, 23, 0),
                LocalDateTime.of(2026, 12, 22, 7, 0)));

        List<Nuit> resultat = nuits.findNuitByUtilisateurOrderByLever(testeur);

        assertEquals(1, resultat.size());
        assertEquals(Duration.ofHours(8), resultat.get(0).getDuree());
    }

    @Test
    void deuxNuitsLeMemeJourParUtilisateurRefusees(){
        Utilisateur testeur = new Utilisateur("testeur", LocalDate.of(2000, 1, 1), "newhash");
        utilisateurs.save(testeur);

        nuits.save(new Nuit(testeur,  LocalDateTime.of(2026, 12, 21, 23, 0),
                LocalDateTime.of(2026, 12, 22, 7, 0)));

        Nuit secondNuit = new Nuit(testeur,  LocalDateTime.of(2026, 12, 22, 0, 0),
                LocalDateTime.of(2026, 12, 22, 7, 0));

        assertThrows(DataIntegrityViolationException.class, ()-> nuits.save(secondNuit));
    }
}