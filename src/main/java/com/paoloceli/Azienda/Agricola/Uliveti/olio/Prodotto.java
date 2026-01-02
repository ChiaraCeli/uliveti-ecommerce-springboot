package com.paoloceli.Azienda.Agricola.Uliveti.olio;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="prodotti")
public class Prodotto {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Il nome è obbligatorio")
    @Size(max = 100, message = "Il nome non può superare 100 caratteri")
    private String nome;

    @NotBlank(message = "Il tipo di oliva è obbligatorio")
    @Size(max = 100, message = "Il tipo di oliva non può superare 100 caratteri")
    private String oliva;

    @NotBlank(message = "La intensità è obbligatoria")
    @Size(max = 50, message = "L'intensità non può superare 50 caratteri")
    private String intensita;

    @Positive(message = "Il prezzo deve essere maggiore di 0")
    private double prezzo;

    @NotBlank(message = "La descrizione è obbligatoria")
    @Column(columnDefinition = "TEXT")
    private String descrizione;

    @NotNull(message = "La data di produzione è obbligatoria")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date prodottoIl;

    private String nomeImmagine;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getOliva() { return oliva; }
    public void setOliva(String oliva) { this.oliva = oliva; }

    public String getIntensita() { return intensita; }
    public void setIntensita(String intensita) { this.intensita = intensita; }

    public double getPrezzo() { return prezzo; }
    public void setPrezzo(double prezzo) { this.prezzo = prezzo; }

    public String getDescrizione() { return descrizione; }
    public void setDescrizione(String descrizione) { this.descrizione = descrizione; }

    public Date getProdottoIl() { return prodottoIl; }
    public void setProdottoIl(Date prodottoIl) { this.prodottoIl = prodottoIl; }

    public String getNomeImmagine() { return nomeImmagine; }
    public void setNomeImmagine(String nomeImmagine) { this.nomeImmagine = nomeImmagine; }
}
