package com.paoloceli.Azienda.Agricola.Uliveti.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.paoloceli.Azienda.Agricola.Uliveti.ordini.Ordine;
import com.paoloceli.Azienda.Agricola.Uliveti.ordini.OrdineRepository;

@Controller
public class OrdineController {

    private final OrdineRepository ordineRepository;

    public OrdineController(OrdineRepository ordineRepository) {
        this.ordineRepository = ordineRepository;
    }

    
    @GetMapping("/ordini")
    public String listaOrdini(Model model) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        // ✅ trova solo ordini di quell'utente
        List<Ordine> ordini = ordineRepository.findByUsernameOrderByIdDesc(username);

        model.addAttribute("ordini", ordini);
        return "ordini/index";
    }

    
    @GetMapping("/ordini/{id}")
    public String dettaglioOrdine(@PathVariable int id, Model model) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        Optional<Ordine> optOrdine = ordineRepository.findById(id);

        if (optOrdine.isEmpty()) {
            return "redirect:/ordini";
        }

        Ordine ordine = optOrdine.get();

        // ✅ sicurezza: l'utente vede solo il proprio ordine
        if (!ordine.getUsername().equals(username)) {
            return "redirect:/ordini";
        }

        model.addAttribute("ordine", ordine);
        return "ordini/dettaglio";
    }
}
