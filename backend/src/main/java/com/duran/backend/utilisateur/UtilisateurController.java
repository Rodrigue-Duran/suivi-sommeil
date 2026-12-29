package com.duran.backend.utilisateur;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {

    private final UtilisateurService service;

    public UtilisateurController(UtilisateurService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProfilUtilisateur creerCompte(@Valid @RequestBody DonneesInscription requete) {
        Utilisateur utilisateur = service.creerCompte(requete.pseudo(), requete.dateNaissance(), requete.motDePasse());
        return utilisateur.toProfil();
            
    }
}