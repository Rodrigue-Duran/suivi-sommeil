package com.duran.backend.connexion;

public class ConnexionRefuseeException extends RuntimeException {

    public ConnexionRefuseeException() {
        super("Pseudo ou mot de passe incorrect");
    }
}