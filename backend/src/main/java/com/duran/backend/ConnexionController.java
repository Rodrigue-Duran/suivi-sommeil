package com.duran.backend;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/connexion")
public class ConnexionController {

    private final UtilisateurService service;

    public ConnexionController(UtilisateurService service){
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public ProfilUtilisateur seConnecter(@Valid @RequestBody DonneesConnexion donneesConnexion){
        Utilisateur utilisateur =  service.verifierConnexion(donneesConnexion.pseudo(), donneesConnexion.motDePasse());
        return utilisateur.toProfil();
    }

}