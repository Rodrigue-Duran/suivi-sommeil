package com.duran.backend.connexion;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.duran.backend.utilisateur.ProfilUtilisateur;
import com.duran.backend.utilisateur.Utilisateur;
import com.duran.backend.utilisateur.UtilisateurService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/connexion")
public class ConnexionController {

    private final UtilisateurService service;
    private final SecurityContextRepository vestiaire;

    public ConnexionController(UtilisateurService service, SecurityContextRepository vestiaire){
        this.service = service;
        this.vestiaire =vestiaire;
    }


    @PostMapping    // spring boot renvoit 200 par defaut
    public ProfilUtilisateur seConnecter(@Valid @RequestBody DonneesConnexion donneesConnexion,
            HttpServletRequest requete, HttpServletResponse reponse) {
        Utilisateur utilisateur = service.verifierConnexion(
                donneesConnexion.pseudo(), donneesConnexion.motDePasse());

        // Nouveau numéro de session, pour qu'un ancien numéro volé ne serve à rien
        requete.getSession();       // cr
        requete.changeSessionId();

        // On note dans la session qui est connecté
        SecurityContext contexte = SecurityContextHolder.createEmptyContext();
        contexte.setAuthentication(UsernamePasswordAuthenticationToken.authenticated(
                utilisateur.getId(), null, List.of()));
        vestiaire.saveContext(contexte, requete, reponse);

        return utilisateur.toProfil();
    }


    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void seDeconnecter(HttpSession session) {
        session.invalidate();
    }

}