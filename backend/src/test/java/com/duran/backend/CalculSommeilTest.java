package com.duran.backend;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class CalculSommeilTest {

    @Test
    void coucherAvantMinuit() {
        LocalDateTime coucher = LocalDateTime.of(2026, 12, 21, 23, 30);
        LocalDateTime lever = LocalDateTime.of(2026, 12, 22, 7, 0);

        Duration duree = CalculSommeil.calculerDuree(coucher, lever);

        assertEquals(Duration.ofMinutes(450), duree);
    }

    @Test
    void coucherApresMinuit(){
        LocalDateTime coucher = LocalDateTime.of(2026, 12, 22, 1, 0);
        LocalDateTime lever = LocalDateTime.of(2026, 12, 22, 8, 0);

        Duration duree =  CalculSommeil.calculerDuree(coucher, lever);

        assertEquals(Duration.ofHours(7), duree);
    }
}