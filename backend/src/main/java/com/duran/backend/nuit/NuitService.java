package com.duran.backend.nuit;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.duran.backend.utilisateur.Utilisateur;
import com.duran.backend.utilisateur.UtilisateurAbsentException;
import com.duran.backend.utilisateur.UtilisateurRepository;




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

    public void supprimerNuit(Long idUtilisateur, Long idNuit) {

        Nuit nuit = nuits.findByIdAndUtilisateurId(idNuit, idUtilisateur)
                        .orElseThrow(()-> new NuitIntrouvableException() );

        nuits.delete(nuit);
    }

    public Nuit modifierNuit(Long idUtilisateur, Long idNuit, LocalDateTime coucher, LocalDateTime lever) {
        Nuit nuit = nuits.findByIdAndUtilisateurId(idNuit, idUtilisateur)
        .orElseThrow(() -> new NuitIntrouvableException());

        LocalDateTime debutDuJour = lever.toLocalDate().atStartOfDay();
        LocalDateTime debutDuLendemain = debutDuJour.plusDays(1);

        boolean ilExisteUneAutreNuitLeMemeJour = nuits.existsByUtilisateurAndLeverGreaterThanEqualAndLeverLessThanAndIdNot(nuit.getUtilisateur(), debutDuJour, debutDuLendemain, idNuit);
        if(ilExisteUneAutreNuitLeMemeJour){
            throw new NuitDejaEnregistreeException();
        }

        nuit.modifier(coucher, lever);
        nuits.save(nuit);

        return  nuit;
    }
}
