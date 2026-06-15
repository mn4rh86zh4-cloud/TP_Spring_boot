package com.example.tp.config;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.stream.Collectors;

@ControllerAdvice
public class GestionnaireExceptionsGlobal {

    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String gererEntiteIntrouvable(EntityNotFoundException ex, Model model) {
        model.addAttribute("codeErreur", "404");
        model.addAttribute("messageErreur", ex.getMessage());
        return "erreur";
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String gererErreurValidation(MethodArgumentNotValidException ex, Model model) {
        String erreurs = ex.getBindingResult().getFieldErrors().stream()
            .map(e -> e.getField() + " : " + e.getDefaultMessage())
            .collect(Collectors.joining(", "));
        model.addAttribute("codeErreur", "400");
        model.addAttribute("messageErreur", "Données invalides : " + erreurs);
        return "erreur";
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String gererErreurGenerale(Exception ex, Model model) {
        model.addAttribute("codeErreur", "500");
        model.addAttribute("messageErreur", "Une erreur interne s'est produite : " + ex.getMessage());
        return "erreur";
    }
}
