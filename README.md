# Azienda Agricola Uliveti – Web App (Spring Boot + Thymeleaf)

Progetto full-stack sviluppato in **Java / Spring Boot** che simula un piccolo e-commerce per la vendita di prodotti agricoli (olio) con funzionalità complete lato utente e lato amministratore.  
L’app include autenticazione, gestione utenti, gestione prodotti con upload immagini, carrello, checkout e storico ordini salvato su database.

Questo progetto nasce come esercizio pratico ma è stato evoluto in ottica portfolio per dimostrare competenze reali su:
- architettura MVC con Spring Boot
- sicurezza e autenticazione (Spring Security)
- persistenza dati con JPA/Hibernate
- CRUD completo e gestione file (upload e rendering immagini)
- logiche tipiche di un e-commerce (carrello, checkout, ordini, storico per utente)

## Quick Start (Docker + Spring Boot)

- Clona la repository
- Crea `.env` file

```bash
cp .env.example .env

``` 

- Avvia MySQL via Docker:
  docker compose up -d

- Avvia l'applicazione:
  ./mvnw spring-boot:run

L'app sarà disponibile all'indirizzo:
http://localhost:8081

### Credenziali Demo

Admin:
- username: `admin`
- password: `1234`

User:
- username: `user`
- password: `4321` 

#### Funzionalità principali

1) Autenticazione & gestione utenti
- Login e registrazione utenti tramite form custom
- Password salvate in modo sicuro con hashing BCrypt
- Ruoli gestiti tramite `ROLE_USER` e `ROLE_ADMIN`
- Protezione delle rotte tramite Spring Security
- Logout e sessione protetta (l’utente deve autenticarsi per accedere alla piattaforma)

2) Area utente (User)
- Lista prodotti (`/prodotti`) con immagini
- Aggiunta prodotti al carrello
- Carrello con riepilogo e rimozione item
- Checkout simulato:
  - creazione ordine su database
  - creazione righe ordine (`OrdineItem`) per ogni prodotto acquistato
  - svuotamento carrello in sessione dopo conferma
- Storico ordini personale:
  - ogni utente vede solo i propri ordini
  - dettaglio ordine con elenco prodotti acquistati e totale

3) Area amministratore (Admin)
- CRUD completo prodotti (create / edit / delete)
- Upload immagini prodotto tramite form e salvataggio in cartella `uploads`
- Visualizzazione immagine attuale in modifica
- Tabelle admin con interfaccia Bootstrap


4) Stack Tecnologico
- Java 17+ / Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA (Hibernate)
- Spring Security
- Thymeleaf
- MySQL
- Bootstrap 5
- Maven


5) Struttura generale (high level)
- `controllers/` → logica di routing e gestione view
- `config/` → configurazione Spring Security e WebConfig (static resources)
- `olio/` → entità Prodotto
- `carrello/` → logica carrello in sessione
- `ordini/` → entità Ordine + OrdineItem + repository
- `utenti/` → entità Utente + repository
- `templates/` → views Thymeleaf (auth, prodotti, carrello, admin, ordini)


6) Setup del progetto

# Requisiti
- Java 17+ (consigliato Java 21)
- Maven (oppure `mvnw.cmd` incluso)
- MySQL installato e attivo
- IDE (IntelliJ / Eclipse / VSCode)

## Configurazione DB MySQL
Crea un database MySQL (esempio):
CREATE DATABASE uliveti;

Assicurati che in `application.properties` siano configurati correttamente:
- URL database
- username/password
- driver
- spring.jpa.hibernate.ddl-auto=update (oppure gestione manuale SQL)

Esempio base:
spring.datasource.url=jdbc:mysql://localhost:3306/uliveti
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

7) Credenziali & Ruoli

**User**
Gli utenti possono registrarsi tramite:
http://localhost:8081/register

Dopo la registrazione:
- l’utente viene salvato nel database
- la password viene criptata (hash BCrypt)
- l’utente riceve ROLE_USER

Admin
L’admin può accedere ai pannelli sotto /admin/** solo se ha ruolo ROLE_ADMIN.

Nota: se vuoi creare un admin manualmente puoi:
- inserire un record nella tabella utenti con ruolo ROLE_ADMIN
- oppure usare un seed iniziale lato codice 


8) Rotte principali

Pubbliche
- /login
- /register
- risorse statiche:
  - /immagini/**
  - /uploads/**
  - /css/**
  - /js/**

Protette (richiedono login)
- /prodotti
- /carrello
- /ordini

Admin
- /admin/prodotti
- /admin/prodotti/nuovo
- /admin/prodotti/modifica?id=...
- /admin/prodotti/elimina?id=...


9) Gestione immagini
- Le immagini “statiche” possono stare in resources/static/immagini
- Le immagini caricate tramite form vengono salvate in uploads/
- Le immagini caricate sono rinominate con timestamp per evitare collisioni:
  1767194745858_nomefile.png
- Per visualizzare correttamente le immagini caricate è presente una configurazione WebConfig
  che espone la cartella uploads/ come risorsa statica accessibile dal browser.

Esempio URL:
http://localhost:8081/uploads/<nomefile>

##### Screenshots

| Login | Prodotti | Carrello | Admin Panel | Nuovo Prodotto |
| ----- | -------- | -------- | ----------- | -------------- |
| ![](screenshots/login.png) | ![](screenshots/prodotti.png) | ![](screenshots/carrello.png) | ![](screenshots/admin.png) | ![](screenshots/nuovo_prodotto.png) |

# Demo

![](screenshots/demo.gif)