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

    @Test
    void laPlusCourteDeTroisNuits() {
        assertEquals(420L, CalculStatistiques.dureeLaPlusCourte(List.of(480L, 420L, 450L)));
    }

    @Test
    void laPlusLongueDeTroisNuits() {
        assertEquals(480L, CalculStatistiques.dureeLaPlusLongue(List.of(420L, 480L, 450L)));
    }

    @Test
    void laPlusCourteNuitDuneListeVideNexistePas(){
        assertNull(CalculStatistiques.dureeLaPlusCourte(List.of()));
    }

    @Test
    void laPlusLongueNuitDuneListeVideNexistePas(){
        assertNull(CalculStatistiques.dureeLaPlusLongue(List.of()));
    }


}
