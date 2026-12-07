# Kafić Vela – konzolna Java aplikacija

Konzolna aplikacija koja simulira rad kafića sa tri uloge: šef, konobar i gost.
Projekat sam radio da bih u praksi naučio OOP, exceptione i rad sa fajlovima u Javi.

## Funkcionalnosti

**Šef** (ulaz sa šifrom)
- dodavanje, prikaz i uklanjanje stolova (najviše 10)
- dodavanje, prikaz i uklanjanje konobara
- pregled i resetovanje kase

**Konobar**
- pregled slobodnih stolova i predaja menija gostima
- pregled svojih stolova i napuštanje stola
- pregled vremena porudžbine
- naplata računa stola (keš ili kartica) i častenje stola

**Gost**
- registracija i prijava, izbor stola
- pregled menija (alkoholna i bezalkoholna pića)
- naručivanje pića (provera godina 18+ i novca)
- pregled računa i novčanika
- plaćanje računa kešom ili karticom

Posle svakog plaćanja račun se upisuje u `.txt` fajl u folderu `racuni/`.

## Šta sam koristio i naučio

- **OOP**
    - enkapsulacija: privatna polja, promena samo kroz metode (`Kes.plati`)
    - nasleđivanje: `AlkoholnoPice` i `BezAlkoholnoPice` nasleđuju `Pice`
    - apstrakcija: apstraktna klasa `Pice` i interfejs `NacinPlacanja`
    - polimorfizam: `Gost.platiRacun(NacinPlacanja ...)` radi i za keš i za karticu
- **Exceptioni:** `IllegalArgumentException` (pogrešna vrednost), `IllegalStateException` (pogrešno stanje), `InputMismatchException` (slova umesto broja), `IOException` (upis u fajl)
- **Rad sa fajlovima:** `PrintWriter`, `FileWriter`, try-with-resources
- `LocalDateTime` i `DateTimeFormatter`, `enum`, paketi, kolekcije (`List`)
- Git i GitHub

## Struktura projekta

src/
kafic/        Main, Kafic, Sto, Konobar, Gost
narucivanje/  Pice, AlkoholnoPice, BezAlkoholnoPice, Racun
enumi/      VrstaAlkohola, VrstaNeAlkohola
placanje/     NacinPlacanja, Kes, Kartica, Novcanik

## Pokretanje

- Java 21
- Otvoriti projekat u IntelliJ IDEA i pokrenuti `kafic/Main.java`
- Šifra za šefa: `sifra123`