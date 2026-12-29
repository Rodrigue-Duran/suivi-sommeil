package com.duran.backend.nuit;

/**
 * NuitDejaEnregistreeException
 */
public class NuitDejaEnregistreeException extends  RuntimeException{

    public NuitDejaEnregistreeException(){
        super("Une nuit est déjà enregistrée pour ce jour");
    }
}
