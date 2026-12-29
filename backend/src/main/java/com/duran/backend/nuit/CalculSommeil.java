package com.duran.backend.nuit;

import java.time.Duration;
import java.time.LocalDateTime;

public class CalculSommeil {

  public static Duration calculerDuree(LocalDateTime coucher, LocalDateTime lever) {
        if(!lever.isAfter(coucher)){
            throw new IllegalArgumentException("Le lever doit être après le coucher");
        }

        Duration duree = Duration.between(coucher, lever);
        if( duree.compareTo(Duration.ofHours(24)) > 0) {
            throw new IllegalArgumentException("Une nuit ne peut pas dépasser 24 heures");
        }
        return duree;
    }
    // ce code peut etre rendu plus modulaire en ajoutant deux methodes
    // checkLeverAfterCoucher  et checkANightDurationIsLessThan24Hours
    // une method checkIntegrityRules qui appelle les deux d'en haut
}