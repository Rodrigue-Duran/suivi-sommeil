package com.duran.backend.nuit;

import java.time.LocalDateTime;

public record ProfilNuit(Long id, LocalDateTime coucher, LocalDateTime lever, long dureeMinutes) {
}