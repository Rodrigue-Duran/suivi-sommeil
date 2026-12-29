package com.duran.backend.utilisateur;

/**
 * UtilisateurAbsentException
 */
public class UtilisateurAbsentException extends RuntimeException {
    public UtilisateurAbsentException(){
        super("L'utilisateur demandé n'existe pas");
    }
}
