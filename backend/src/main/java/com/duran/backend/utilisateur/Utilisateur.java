package com.duran.backend.utilisateur;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private String pseudo;
    private LocalDate dateNaissance;
    private String motDePasseHache;

    protected Utilisateur() {
    }

    public Utilisateur(String pseudo, LocalDate dateNaissance, String motDePasseHache) {
        this.pseudo = pseudo;
        this.dateNaissance = dateNaissance;
        this.motDePasseHache = motDePasseHache;
    }

    public Long getId() {
        return id;
    }

    public String getPseudo() {
        return pseudo;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public String getMotDePasseHache() {
        return motDePasseHache;
    }

    public ProfilUtilisateur toProfil() {
        return new ProfilUtilisateur(id, pseudo, dateNaissance);
    }
}
