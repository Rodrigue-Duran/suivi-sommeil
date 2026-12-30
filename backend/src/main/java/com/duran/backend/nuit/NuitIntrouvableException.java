package com.duran.backend.nuit;

public class NuitIntrouvableException extends RuntimeException{
    
    public NuitIntrouvableException(){
        super("Cette nuit n'existe pas");
    }
}