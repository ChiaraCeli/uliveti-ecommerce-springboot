package com.paoloceli.Azienda.Agricola.Uliveti.controllers;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.paoloceli.Azienda.Agricola.Uliveti.carrello.Carrello;

@ControllerAdvice
public class GlobalModelAttributes {

    @ModelAttribute("numeroCarrello")
    public int numeroCarrello(@ModelAttribute(value = "carrello", binding = false) Carrello carrello) {
        if (carrello == null) return 0;
        return carrello.getItems().size();
    }
}
