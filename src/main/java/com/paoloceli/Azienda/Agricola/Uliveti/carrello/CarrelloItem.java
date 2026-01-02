package com.paoloceli.Azienda.Agricola.Uliveti.carrello;

import com.paoloceli.Azienda.Agricola.Uliveti.olio.Prodotto;

public class CarrelloItem {

    private Prodotto prodotto;
    private int quantita;

    public CarrelloItem(Prodotto prodotto, int quantita) {
        this.prodotto = prodotto;
        this.quantita = quantita;
    }

    public Prodotto getProdotto() {
        return prodotto;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public void incrementa(int qta) {
        this.quantita += qta;
    }

    public double getSubTotale() {
        return prodotto.getPrezzo() * quantita;
    }
}
