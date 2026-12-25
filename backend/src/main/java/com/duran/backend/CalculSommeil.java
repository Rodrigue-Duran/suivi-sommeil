package com.duran.backend;

import java.time.Duration;
import java.time.LocalDateTime;

public class CalculSommeil {

  public static Duration calculerDuree(LocalDateTime coucher, LocalDateTime lever) {
        if (!lever.isAfter(coucher)) {
            throw new IllegalArgumentException("Le lever doit être après le coucher");
        }
        
        return Duration.between(coucher, lever);
    }
}