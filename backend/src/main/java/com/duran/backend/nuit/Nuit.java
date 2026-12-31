package com.duran.backend.nuit;


import java.time.Duration;
import java.time.LocalDateTime;

import com.duran.backend.utilisateur.Utilisateur;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Nuit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_user")
    private Utilisateur utilisateur;

    private LocalDateTime coucher;
    private LocalDateTime lever;

    protected Nuit(){
    }

    public Nuit(Utilisateur utilisateur, LocalDateTime coucher, LocalDateTime lever){
        CalculSommeil.calculerDuree(coucher, lever); // on verifit les regles d'integrites pour une nuit
        verifierApresNaissance(utilisateur, coucher);
        this.utilisateur = utilisateur;
        this.coucher = coucher;
        this.lever = lever;
    }

    public Long getId(){
        return  this.id;
    }

    public Utilisateur getUtilisateur() {
        return this.utilisateur;
    } 

    public LocalDateTime getCoucher(){
        return  this.coucher;
    }

    public LocalDateTime getLever(){
        return  this.lever;
    }

    /**
     * 
     * @return le nombre d'heures entre le coucher et le lever
     */
    public Duration getDuree(){
        return CalculSommeil.calculerDuree(coucher, lever);
    }

    /**
     * 
     * @return les données d'une nuit sans exposer d'informations sur l'utilisateur
     *      id nuit, debut, fin, duree en minutes
     */
    public ProfilNuit toProfil(){
        return  new ProfilNuit(id, coucher, lever, getDuree().toMinutes());
    }

    public void modifier(LocalDateTime coucher, LocalDateTime lever) {
        CalculSommeil.calculerDuree(coucher, lever);
        verifierApresNaissance(this.utilisateur, coucher);
        this.coucher = coucher;
        this.lever = lever;
    }

    private static void verifierApresNaissance(Utilisateur utilisateur, LocalDateTime coucher) {
        if (coucher.toLocalDate().isBefore(utilisateur.getDateNaissance())) {
            throw new NuitAvantNaissanceException();
        }
    }
}