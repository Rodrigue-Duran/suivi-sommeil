package com.duran.backend.statistique;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;


import org.junit.jupiter.api.Test;

public class CalculStatistiquesTest {

    @Test
    void moyenneDeTroisNuits() {
        assertEquals(450L, CalculStatistiques.dureeMoyenne(List.of(480L, 420L, 450L)));
    }

    @Test
    void sansNuitPasDeMoyenne() {
        assertNull(CalculStatistiques.dureeMoyenne(List.of()));
    }
}
