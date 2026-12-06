# PawPal Kartoteka

## O projektu

PawPal Kartoteka je desktop aplikacija za evidenciju pasa u skloništu, razvijena u Javi koristeći Java Swing za grafički interfejs i MongoDB za čuvanje podataka.


## Instalacija i pokretanje

1. Klonirati repozitorij i otvoriti projekat u IntelliJ IDEA.
2. Dodati biblioteke iz direktorija `lib` kroz File > Project Structure > Modules > Dependencies.
3. Pokrenuti MongoDB server na adresi `mongodb://localhost:27017`.
4. Pokrenuti `Main.java`.

Podaci se čuvaju u bazi `JavaMongoDB`, unutar kolekcije `psi`.

## Funkcionalnosti i način korištenja

- **Upis** – popunjavanje polja i dodavanje novog psa.
- **Ažuriranje** – odabir psa iz tabele, izmjena podataka i klik na dugme "Ažuriranje".
- **Brisanje** – brisanje odabranog psa uz potvrdu korisnika.
- **Udomljavanje** – promjena statusa psa u "Udomljen" bez brisanja iz baze.
- **Export u TXT** – generisanje izvještaja o ukupnom broju pasa, broju pasa prema statusu i veličini.

Tabela se automatski osvježava nakon izvršenih promjena. Ime i pasmina ne mogu biti prazni, a dob ne smije biti negativan broj.

Ukoliko je kolekcija prazna, automatski se dodaju četiri početna psa: Rex, Luna, Boris i Zara.

## Struktura projekta

- **Main.java** – pokretanje aplikacije.
- **MongoDBConnection.java** – povezivanje sa bazom.
- **Pas.java** – model psa i konverzija u MongoDB dokument.
- **PasDAO.java** – operacije nad bazom podataka.
- **PawPal.java** – grafički interfejs i obrada korisničkih akcija.
- **PawPal.form** – raspored elemenata grafičkog interfejsa.
- **lib/** – potrebne MongoDB biblioteke.

## Izvještaj

Datoteka `izvjestaj.txt` generiše se u radnom direktoriju projekta. Prilikom svakog novog exporta prethodni izvještaj zamjenjuje se novim.

