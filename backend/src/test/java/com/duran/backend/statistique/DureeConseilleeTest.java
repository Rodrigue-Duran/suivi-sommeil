package com.duran.backend.statistique;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

public class DureeConseilleeTest {

    private static final LocalDate NAISSANCE = LocalDate.of(2008, 12, 29);

    @Test
    void laVeilleDeSes18AnsEncoreAdolescent() {
        assertEquals(new DureeConseillee(480, 600),
                DureeConseillee.pour(NAISSANCE, LocalDate.of(2026, 12, 28)));
    }

    @Test
    void leJourDeSes18AnsDevientAdulte() {
        assertEquals(new DureeConseillee(420, 540),
                DureeConseillee.pour(NAISSANCE, LocalDate.of(2026, 12, 29)));
    }

    @Test
    void leJourDeSes65AnsChangeDeTranche() {
        assertEquals(new DureeConseillee(420, 480),
                DureeConseillee.pour(NAISSANCE, LocalDate.of(2073, 12, 29)));
    }

    @Test
    void lesDeuxLimitesSontComprises() {
        DureeConseillee adulte = DureeConseillee.pour(NAISSANCE, LocalDate.of(2026, 12, 29));

        assertFalse(adulte.contient(419));
        assertTrue(adulte.contient(420));
        assertTrue(adulte.contient(540));
        assertFalse(adulte.contient(541));
    }
}
