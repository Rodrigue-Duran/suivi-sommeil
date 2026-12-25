package com.duran.backend;

import java.time.Duration;
import java.time.LocalDateTime;

public class CalculSommeil {

    public static Duration calculerDuree(LocalDateTime coucher, LocalDateTime lever) {
        return  Duration.between(coucher, lever);
    }
}