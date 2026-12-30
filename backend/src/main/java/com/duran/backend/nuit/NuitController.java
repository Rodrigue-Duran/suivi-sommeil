package com.duran.backend.nuit;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/nuits")
public class NuitController {

    private NuitService service;

    public NuitController(NuitService service){
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProfilNuit enregistrer(@AuthenticationPrincipal Long idUtilisateur,
            @Valid @RequestBody DonneesNuit donnees) {

        return service.enregistrerNuit(idUtilisateur, donnees.coucher(), donnees.lever()).toProfil();
    }

    @GetMapping
    public List<ProfilNuit> lister(@AuthenticationPrincipal Long idUtilisateur) {
        return service.listerNuits(idUtilisateur)
                    .stream()
                    .map(nuit ->nuit.toProfil())
                    .toList();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)  //code = 204
    public void supprimer(@AuthenticationPrincipal Long idUtilisateur, @PathVariable Long id) {
        service.supprimerNuit(idUtilisateur, id);
    }


    @PutMapping("/{id}")
    public ProfilNuit modifier(@AuthenticationPrincipal Long idUtilisateur,
            @PathVariable Long id, @Valid @RequestBody DonneesNuit donnees) {

       return service.modifierNuit(idUtilisateur, id, donnees.coucher(), donnees.lever())
                    .toProfil();
    }
}