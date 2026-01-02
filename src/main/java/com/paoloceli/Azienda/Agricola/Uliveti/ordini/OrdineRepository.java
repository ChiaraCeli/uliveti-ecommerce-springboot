package com.paoloceli.Azienda.Agricola.Uliveti.ordini;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdineRepository extends JpaRepository<Ordine, Integer> {

    List<Ordine> findByUsernameOrderByIdDesc(String username);
}
