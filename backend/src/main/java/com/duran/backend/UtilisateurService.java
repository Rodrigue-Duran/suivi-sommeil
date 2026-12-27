package com.duran.backend;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurs;
    private final PasswordEncoder encodeur;

    public UtilisateurService(UtilisateurRepository utilisateurs, PasswordEncoder encodeur) {
        this.utilisateurs = utilisateurs;
        this.encodeur = encodeur;
    }

    public Utilisateur creerCompte(String pseudo, LocalDate dateNaissance, String motDePasse) {
        Optional<Utilisateur> utilisateur =  utilisateurs.findUtilisateurByPseudo(pseudo);

        if(utilisateur.isPresent()){
            throw new  PseudoDejaPrisException();
        }

        String motDePasseHashe = encodeur.encode(motDePasse);
        Utilisateur utilisateurCree = utilisateurs.save(new Utilisateur(pseudo, dateNaissance, motDePasseHashe));
        
        return  utilisateurCree;
    }
}