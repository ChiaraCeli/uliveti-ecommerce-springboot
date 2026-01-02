package com.paoloceli.Azienda.Agricola.Uliveti.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GeneraPassword {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        System.out.println(encoder.encode("1234"));
    }
}
