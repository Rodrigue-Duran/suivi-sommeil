package com.duran.backend.erreur;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.duran.backend.connexion.ConnexionRefuseeException;
import com.duran.backend.nuit.NuitAvantNaissanceException;
import com.duran.backend.nuit.NuitDejaEnregistreeException;
import com.duran.backend.nuit.NuitIntrouvableException;
import com.duran.backend.utilisateur.PseudoDejaPrisException;
import com.duran.backend.utilisateur.UtilisateurAbsentException;


/**
 * 
 * GestionErreurs: Represente qui attrape et gère des types definit d'exception pouvant survenir dans les controllers
 * return une requete http avec un status et un message adequat selon lexception qui est attrapé.
 */
@RestControllerAdvice
public class GestionErreurs {

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail saisieIncorrecte(IllegalArgumentException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)    // 400 ta demande est mal rempli
    public ProblemDetail champsIncorrects(MethodArgumentNotValidException e) {
        String messages = e.getBindingResult().getFieldErrors().stream()
                .map(erreur -> erreur.getDefaultMessage())
                .collect(Collectors.joining(". "));
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, messages);
    }

    @ExceptionHandler(PseudoDejaPrisException.class)        // 409 => la demande est correcte mais elle entre en confit avec ce qui exisre deja 
    public ProblemDetail pseudoDejaPris(PseudoDejaPrisException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(ConnexionRefuseeException.class)  // 401 => je ne sais pas qui tu es
    public ProblemDetail connexionRefusee(ConnexionRefuseeException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, e.getMessage());
    }

    
    @ExceptionHandler(NuitDejaEnregistreeException.class)  // 409 => la demande est correcte mais elle entre en confit avec ce qui exisre deja 
    public ProblemDetail nuitDejaEnregistree(NuitDejaEnregistreeException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(UtilisateurAbsentException.class)  // 401 => on ne sait plus qui fait la demande
    public ProblemDetail utilisateurAbsent(UtilisateurAbsentException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, e.getMessage());
    }

    @ExceptionHandler(NuitIntrouvableException.class)  // 401 => on ne sait plus qui fait la demande
    public ProblemDetail nuitIntrouvable(NuitIntrouvableException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(NuitAvantNaissanceException.class)  // 400 => la date saisie est impossible
    public ProblemDetail nuitAvantNaissance(NuitAvantNaissanceException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
    }


}