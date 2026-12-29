package com.duran.backend;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;


@Service
public class NuitService{
    private NuitRepository nuits;
    private UtilisateurRepository utilisateurs;

    public NuitService(NuitRepository nuits, UtilisateurRepository utilisateurs){
        this.nuits = nuits;
        this.utilisateurs = utilisateurs;
    }


    public Nuit enregistrerNuit(Long idUtilisateur, LocalDateTime coucher, LocalDateTime lever) {
        Utilisateur utilisateur = utilisateurs.findById(idUtilisateur)
        .orElseThrow(() -> new UtilisateurAbsentException());

        Nuit nuit = new Nuit(utilisateur, coucher, lever);

        LocalDateTime debutDuJour = lever.toLocalDate().atStartOfDay();
        LocalDateTime debutDuLendemain = debutDuJour.plusDays(1);

        if(nuits.existsByUtilisateurAndLeverGreaterThanEqualAndLeverLessThan(utilisateur, debutDuJour, debutDuLendemain)){
            throw new NuitDejaEnregistreeException();
        }

        Nuit nuitEnregistree =  nuits.save(nuit);

        return nuitEnregistree;
    }

    public List<Nuit> listerNuits(Long idUtilisateur) {
        Utilisateur utilisateur = utilisateurs.findById(idUtilisateur)
                                .orElseThrow(()-> new UtilisateurAbsentException());
        
        return nuits.findNuitByUtilisateurOrderByLever(utilisateur);
    }
}
