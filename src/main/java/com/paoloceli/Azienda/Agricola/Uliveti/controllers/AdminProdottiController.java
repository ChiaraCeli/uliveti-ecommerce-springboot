package com.paoloceli.Azienda.Agricola.Uliveti.controllers;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.paoloceli.Azienda.Agricola.Uliveti.olio.Prodotto;
import com.paoloceli.Azienda.Agricola.Uliveti.servizi.DepositoProdotti;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin/prodotti")
public class AdminProdottiController {

    @Autowired
    private DepositoProdotti deposito;

    @GetMapping({ "", "/" })
    public String listaProdotti(Model model) {
        List<Prodotto> prodotti = deposito.findAll();
        model.addAttribute("prodotti", prodotti);
        return "admin/prodotti/index";
    }

    // ✅ Mostra form
    @GetMapping("/nuovo")
    public String nuovoProdottoForm(Model model) {
        model.addAttribute("prodotto", new Prodotto());
        return "admin/prodotti/nuovo";
    }

    @GetMapping("/modifica")
    public String modificaProdottoForm(@RequestParam int id, Model model, RedirectAttributes redirectAttributes) {

        Prodotto prodotto = deposito.findById(id).orElse(null);

        if (prodotto == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Prodotto non trovato");
            return "redirect:/admin/prodotti";
        }

        model.addAttribute("prodotto", prodotto);
        return "admin/prodotti/modifica";
    }

    @GetMapping("/elimina")
    public String eliminaProdotto(@RequestParam int id, RedirectAttributes redirectAttributes) {

        Prodotto prodotto = deposito.findById(id).orElse(null);

        if (prodotto == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Prodotto non trovato");
            return "redirect:/admin/prodotti";
        }

        deposito.delete(prodotto);

        redirectAttributes.addFlashAttribute("successMessage", "🗑️ Prodotto eliminato con successo!");
        return "redirect:/admin/prodotti";
    }

    @PostMapping("/modifica")

    public String salvaModificaProdotto(
            @RequestParam int id,
            @RequestParam("file") MultipartFile file,
            @Valid @ModelAttribute("prodotto") Prodotto prodotto,
            BindingResult result,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "admin/prodotti/modifica";
        }

        prodotto.setId(id);

        // recupera immagine esistente
        Prodotto prodottoEsistente = deposito.findById(id).orElse(null);
        if (prodottoEsistente == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Prodotto non trovato");
            return "redirect:/admin/prodotti";
        }

        // se non carichi file nuovo → mantieni vecchio
        if (file == null || file.isEmpty()) {
            prodotto.setNomeImmagine(prodottoEsistente.getNomeImmagine());
        } else {
            try {
                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename().replaceAll("\\s+", "");
                Path uploadPath = Paths.get(System.getProperty("user.dir"), "uploads");

                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                Files.copy(file.getInputStream(), uploadPath.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
                prodotto.setNomeImmagine(fileName);

            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("errorMessage", "Errore upload immagine");
                return "redirect:/admin/prodotti/modifica?id=" + id;
            }
        }

        deposito.save(prodotto);

        redirectAttributes.addFlashAttribute("successMessage", "✅ Prodotto aggiornato con successo!");
        return "redirect:/admin/prodotti";
    }

    // ✅ Salva prodotto
    @PostMapping("/nuovo")
    public String creaProdotto(
            @Valid @ModelAttribute("prodotto") Prodotto prodotto,
            BindingResult result,
            @RequestParam("file") MultipartFile file,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (file.isEmpty()) {
            result.rejectValue("nomeImmagine", "error.nomeImmagine", "Devi caricare un'immagine");
        }

        if (result.hasErrors()) {
            return "admin/prodotti/nuovo";
        }

        try {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename().replaceAll("\\s+", "");
            Path uploadPath = Paths.get("uploads");

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Files.copy(file.getInputStream(), uploadPath.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);

            prodotto.setNomeImmagine(fileName);

        } catch (Exception e) {
            result.reject("globalError", "Errore durante l'upload dell'immagine");
            return "admin/prodotti/nuovo";
        }

        deposito.save(prodotto);

        redirectAttributes.addFlashAttribute("successMessage", "✅ Prodotto creato con successo!");
        return "redirect:/admin/prodotti";
    }
}
