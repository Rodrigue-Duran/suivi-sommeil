package com.duran.backend.nuit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Duration;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class CalculSommeilTest {

    @Test
    void coucherAvantMinuitDoitDonnerLaBonneDuree() {
        LocalDateTime coucher = LocalDateTime.of(2026, 12, 21, 23, 30);
        LocalDateTime lever = LocalDateTime.of(2026, 12, 22, 7, 0);

        Duration duree = CalculSommeil.calculerDuree(coucher, lever);

        assertEquals(Duration.ofMinutes(450), duree);
    }

    @Test
    void coucherApresMinuitDoitDonnerLaBonneDuree(){
        LocalDateTime coucher = LocalDateTime.of(2026, 12, 22, 1, 0);
        LocalDateTime lever = LocalDateTime.of(2026, 12, 22, 8, 0);

        Duration duree =  CalculSommeil.calculerDuree(coucher, lever);

        assertEquals(Duration.ofHours(7), duree);
    }

    @Test
    void leverAvantCoucherEstRefuse() {
        LocalDateTime coucher = LocalDateTime.of(2026, 12, 22, 23, 0);
        LocalDateTime lever = LocalDateTime.of(2026, 12, 22, 7, 0);

        assertThrows(IllegalArgumentException.class, () -> CalculSommeil.calculerDuree(coucher, lever));
    }

    @Test
    void heuresIdentiquesRefusees(){
        LocalDateTime coucher = LocalDateTime.of(2026, 12, 22, 23, 0);
        LocalDateTime lever = LocalDateTime.of(2026, 12, 22, 23, 0);

        assertThrows(IllegalArgumentException.class, () -> CalculSommeil.calculerDuree(coucher, lever));
    }

    @Test
    void nuitDePlusDe24HeuresRefusee(){
        LocalDateTime coucher = LocalDateTime.of(2026, 12, 21, 22, 0);
        LocalDateTime lever = LocalDateTime.of(2026, 12, 22, 23, 0);

        assertThrows(IllegalArgumentException.class, () -> CalculSommeil.calculerDuree(coucher, lever) );
    }
}