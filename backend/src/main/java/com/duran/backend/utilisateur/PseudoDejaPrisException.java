package com.duran.backend.utilisateur;

public class PseudoDejaPrisException extends RuntimeException {

    public PseudoDejaPrisException() {
        super("Ce pseudo est déjà utilisé pour un autre compte");
    }
}