package com.paoloceli.Azienda.Agricola.Uliveti.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import com.paoloceli.Azienda.Agricola.Uliveti.carrello.Carrello;
import com.paoloceli.Azienda.Agricola.Uliveti.carrello.CarrelloItem;
import com.paoloceli.Azienda.Agricola.Uliveti.olio.Prodotto;
import com.paoloceli.Azienda.Agricola.Uliveti.ordini.Ordine;
import com.paoloceli.Azienda.Agricola.Uliveti.ordini.OrdineItem;
import com.paoloceli.Azienda.Agricola.Uliveti.ordini.OrdineRepository;
import com.paoloceli.Azienda.Agricola.Uliveti.servizi.DepositoProdotti;

@Controller
@SessionAttributes("carrello")
public class ControllerCarrello {

    @Autowired
    private DepositoProdotti depo;
    private final OrdineRepository ordineRepository;

    public ControllerCarrello(OrdineRepository ordineRepository) {
        this.ordineRepository = ordineRepository;
    }

    // crea il carrello in sessione se non esiste
    @ModelAttribute("carrello")
    public Carrello carrello() {
        return new Carrello();
    }

    // pagina carrello
    @GetMapping("/carrello")
    public String mostraCarrello(@ModelAttribute("carrello") Carrello carrello, Model model) {
        model.addAttribute("items", carrello.getItems());
        model.addAttribute("totale", carrello.getTotale());
        return "carrello/index";
    }

    // aggiungi prodotto
    @GetMapping("/carrello/add")
    public String aggiungiAlCarrello(
            @RequestParam int id,
            @RequestParam(defaultValue = "1") int quantita,
            @ModelAttribute("carrello") Carrello carrello) {
        Prodotto prodotto = depo.findById(id).orElse(null);
        if (prodotto != null) {
            carrello.add(prodotto, quantita);
        }
        return "redirect:/prodotti";
    }

    // rimuovi prodotto
    @GetMapping("/carrello/remove")
    public String rimuoviDalCarrello(@RequestParam int id,
            @ModelAttribute("carrello") Carrello carrello) {
        carrello.removeById(id);
        return "redirect:/carrello";
    }

    @GetMapping("/carrello/removeQuantity")
    public String rimuoviQuantitaDalCarrello(
            @RequestParam int id,
            @RequestParam int quantita,
            @ModelAttribute("carrello") Carrello carrello) {
        if (quantita > 0) {
            carrello.removeQuantity(id, quantita);
        }
        return "redirect:/carrello";
    }

    // checkout (svuota carrello e mostra conferma)
    @PostMapping("/carrello/checkout")
    public String checkout(@ModelAttribute("carrello") Carrello carrello,
            Model model,
            SessionStatus status) {

        if (carrello.isEmpty()) {
            return "redirect:/carrello";
        }

        // ✅ prendi username loggato
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        // ✅ crea ordine
        Ordine ordine = new Ordine();
        ordine.setTotale(carrello.getTotale());
        ordine.setUsername(username);

        // ✅ ogni prodotto nel carrello diventa una riga OrdineItem (quantità = 1)
        for (CarrelloItem item : carrello.getItems()) {

            Prodotto prodotto = item.getProdotto();

            OrdineItem ordineItem = new OrdineItem();
            ordineItem.setProdottoId(prodotto.getId());
            ordineItem.setNome(prodotto.getNome());
            ordineItem.setPrezzo(prodotto.getPrezzo());
            ordineItem.setQuantita(item.getQuantita());

            ordine.aggiungiItem(ordineItem);
        }

        // ✅ salva ordine e items (cascade)
        ordineRepository.save(ordine);

        // ✅ svuota carrello sessione
        status.setComplete();

        // ✅ dati per pagina conferma
        model.addAttribute("ordineId", ordine.getId());
        model.addAttribute("totale", ordine.getTotale());
        model.addAttribute("numeroArticoli", ordine.getItems().size());

        return "carrello/checkout";
    }

}
