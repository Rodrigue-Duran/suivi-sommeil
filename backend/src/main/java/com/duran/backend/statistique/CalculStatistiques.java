package com.duran.backend.statistique;

import java.util.List;

public class CalculStatistiques {

    public static Long dureeMoyenne(List<Long> dureesMinutes) {
        int n = dureesMinutes.size();
        if(n==0){
            return null;
        }
        return  dureesMinutes.stream().mapToLong(Long::longValue).sum() / n ;
        
    }
}
