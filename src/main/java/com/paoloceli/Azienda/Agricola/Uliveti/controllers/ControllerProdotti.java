package com.paoloceli.Azienda.Agricola.Uliveti.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.paoloceli.Azienda.Agricola.Uliveti.carrello.Carrello;
import com.paoloceli.Azienda.Agricola.Uliveti.olio.Prodotto;
import com.paoloceli.Azienda.Agricola.Uliveti.servizi.DepositoProdotti;

@Controller
@RequestMapping("/prodotti")
@SessionAttributes("carrello")  // ✅ IMPORTANTE
public class ControllerProdotti {

    @Autowired
    private DepositoProdotti depo;

    // ✅ crea carrello se non esiste in sessione
    @ModelAttribute("carrello")
    public Carrello carrello() {
        return new Carrello();
    }

    @GetMapping({"", "/"})
    public String mostraListaProdotti(Model model, @ModelAttribute("carrello") Carrello carrello) {

        List<Prodotto> prodotti = depo.findAll();
        model.addAttribute("prodotti", prodotti);

        
        model.addAttribute("numeroCarrello", carrello.getItems().size());

        return "prodotti/index";
    }
}
