package com.paoloceli.Azienda.Agricola.Uliveti.carrello;

import java.util.ArrayList;
import java.util.List;

import com.paoloceli.Azienda.Agricola.Uliveti.olio.Prodotto;

public class Carrello {

    private List<CarrelloItem> items = new ArrayList<>();

    public List<CarrelloItem> getItems() {
        return items;
    }

    public void add(Prodotto prodotto, int quantita) {

        // se già presente, incrementa quantità
        for (CarrelloItem item : items) {
            if (item.getProdotto().getId() == prodotto.getId()) {
                item.incrementa(quantita);
                return;
            }
        }

        // se non presente, crea nuova riga
        items.add(new CarrelloItem(prodotto, quantita));
    }

    public void removeById(long id) {
        items.removeIf(item -> item.getProdotto().getId() == id);
    }

    public void decrementa(long id) {
        for (int i = 0; i < items.size(); i++) {
            CarrelloItem item = items.get(i);
            if (item.getProdotto().getId() == id) {
                item.setQuantita(item.getQuantita() - 1);
                if (item.getQuantita() <= 0) {
                    items.remove(i);
                }
                return;
            }
        }
    }

    public void removeQuantity(long prodottoId, int quantitaDaRimuovere) {

        for (int i = 0; i < items.size(); i++) {

            CarrelloItem item = items.get(i);

            if (item.getProdotto().getId() == prodottoId) {

                int nuovaQuantita = item.getQuantita() - quantitaDaRimuovere;

                if (nuovaQuantita <= 0) {
                    // se tolgo tutto (o più) → rimuovo la riga
                    items.remove(i);
                } else {
                    item.setQuantita(nuovaQuantita);
                }

                return;
            }
        }
    }

    public void clear() {
        items.clear();
    }

    public double getTotale() {
        return items.stream().mapToDouble(CarrelloItem::getSubTotale).sum();
    }

    public int getNumeroProdotti() {
        return items.stream().mapToInt(CarrelloItem::getQuantita).sum();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
