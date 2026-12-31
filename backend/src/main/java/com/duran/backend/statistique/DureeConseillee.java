package com.duran.backend.statistique;

import java.time.LocalDate;
import java.time.Period;

public record DureeConseillee(long minMinutes, long maxMinutes) {

    public static DureeConseillee pour(LocalDate dateNaissance, LocalDate jourDeLaNuit) {
        int age = Period.between(dateNaissance, jourDeLaNuit).getYears();

        if (age < 14) {
            return new DureeConseillee(9 * 60, 11 * 60);
        }
        //  14 à 17 ans, 8 à 10 h
        if(age>=14 && age<=17){
            return new DureeConseillee(8 * 60, 10 * 60);
        }
        // 18 à 64 ans, 7 à 9 h
        if(age>=18 && age<=64){
            return new DureeConseillee(7 * 60, 9 * 60);
        }
        //  65 ans et plus, 7 à 8 h
        if(age>=65){
            return new DureeConseillee(7 * 60, 8 * 60);
        }
        return  null;
    }

    public boolean contient(long dureeMinutes) {
       return minMinutes<= dureeMinutes && dureeMinutes <= maxMinutes;
    }
}