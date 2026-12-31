package com.duran.backend.statistique;

import java.util.List;

public class CalculStatistiques {

    public static Long dureeMoyenne(List<Long> dureesMinutes) {
        int n = dureesMinutes.size();
        return n>0?  (dureesMinutes.stream().mapToLong(Long::longValue).sum() / n) : null;
        
    }

    public static Long dureeLaPlusCourte(List<Long> dureesMinutes) {
        return dureesMinutes.stream().min(Long::compare).orElse(null);
    }

    public static Long dureeLaPlusLongue(List<Long> dureesMinutes) {
        return dureesMinutes.stream().max(Long::compare).orElse(null);
    }
}
