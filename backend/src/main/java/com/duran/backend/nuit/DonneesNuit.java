package com.duran.backend.nuit;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

public record DonneesNuit(
        @NotNull(message = "L'heure de coucher est obligatoire")
        LocalDateTime coucher,

        @NotNull(message = "L'heure de lever est obligatoire")
        LocalDateTime lever
) {
}
