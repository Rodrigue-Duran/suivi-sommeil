package com.duran.backend.utilisateur;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.duran.backend.connexion.ConnexionRefuseeException;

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

    public Utilisateur verifierConnexion(String pseudo, String motDePasse) {
        // 1. cherche l'utilisateur par son pseudo
        // 2. s'il n'existe pas, lance ConnexionRefuseeException
        // 3. si le mot de passe ne correspond pas, lance la même exception
        // 4. sinon, renvoie l'utilisateur

        Optional<Utilisateur> utilisateur =  utilisateurs.findUtilisateurByPseudo(pseudo);
        if(utilisateur.isEmpty()){
            throw new ConnexionRefuseeException();
        }

        boolean leMotDePasseEstIncorrecte = !encodeur.matches(motDePasse, utilisateur.get().getMotDePasseHache());
        if(leMotDePasseEstIncorrecte){
            throw new ConnexionRefuseeException();
        }

        return  utilisateur.get();
    }
}