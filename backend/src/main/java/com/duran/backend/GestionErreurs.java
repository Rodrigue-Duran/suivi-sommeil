package com.duran.backend;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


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

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail champsIncorrects(MethodArgumentNotValidException e) {
        String messages = e.getBindingResult().getFieldErrors().stream()
                .map(erreur -> erreur.getDefaultMessage())
                .collect(Collectors.joining(". "));
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, messages);
    }

    @ExceptionHandler(PseudoDejaPrisException.class)
    public ProblemDetail pseudoDejaPris(PseudoDejaPrisException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(ConnexionRefuseeException.class)  // 401 => je ne sais pas qui tu es
    public ProblemDetail connexionRefusee(ConnexionRefuseeException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, e.getMessage());
    }
}