package com.paoloceli.Azienda.Agricola.Uliveti.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.paoloceli.Azienda.Agricola.Uliveti.utenti.Utente;
import com.paoloceli.Azienda.Agricola.Uliveti.utenti.UtenteRepository;

@Controller
public class RegisterController {

    @Autowired
    private UtenteRepository utenteRepo;

    @Autowired
    private PasswordEncoder encoder;

    @GetMapping("/register")
    public String registerForm() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           Model model) {

        if (utenteRepo.findByUsername(username).isPresent()) {
            model.addAttribute("errorMessage", "Username già esistente.");
            return "auth/register";
        }

        Utente u = new Utente();
        u.setUsername(username);
        u.setPassword(encoder.encode(password));
        u.setRuolo("ROLE_USER");

        utenteRepo.save(u);

        return "redirect:/login?registered";
    }
}
