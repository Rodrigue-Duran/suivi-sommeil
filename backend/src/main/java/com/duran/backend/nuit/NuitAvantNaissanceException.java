package com.duran.backend.nuit;

public class NuitAvantNaissanceException extends RuntimeException {

    public NuitAvantNaissanceException() {
        super("Cette nuit est avant ta date de naissance");
    }
}
