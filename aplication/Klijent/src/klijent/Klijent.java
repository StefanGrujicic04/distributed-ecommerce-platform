package klijent;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Klijent {

    static Scanner sc = new Scanner(System.in);
    static String serverUrl = "http://localhost:8080/centralni-server/api";
    
    // cuvamo podatke ulogovanog korisnika
    static int korisnikId = -1;
    static String korisnickoIme = "";
    static String ime = "";
    static boolean ulogovan = false;

    public static void main(String[] args) {
        System.out.println("=== Dobrodosli u sistem ===");

        while (true) {
            if (!ulogovan) {
                prikaziMeniNeUlogovan();
            } else {
                prikaziMeniUlogovan();
            }
        }
    }

    // ================================
    // MENIJI
    // ================================

    static void prikaziMeniNeUlogovan() {
        System.out.println("\n--- MENI ---");
        System.out.println("1. Prijava");
        System.out.println("0. Izlaz");
        System.out.print("Izbor: ");
        String izbor = sc.nextLine();

        switch (izbor) {
            case "1":
                prijava();
                break;
            case "0":
                System.out.println("Dovidjenja!");
                System.exit(0);
            default:
                System.out.println("Nepoznata opcija!");
        }
    }

    static void prikaziMeniUlogovan() {
        System.out.println("\n--- MENI [" + korisnickoIme + "] ---");
        System.out.println("1.  Svi gradovi");
        System.out.println("2.  Svi korisnici");
        System.out.println("3.  Kreiraj grad");
        System.out.println("4.  Kreiraj korisnika");
        System.out.println("5.  Dodaj novac");
        System.out.println("6.  Promeni adresu");
        System.out.println("7.  Sve kategorije");
        System.out.println("8.  Kreiraj kategoriju");
        System.out.println("9.  Kreiraj artikal");
        System.out.println("10. Moji artikli");
        System.out.println("11. Promeni cenu artikla");
        System.out.println("12. Postavi popust");
        System.out.println("13. Dodaj u korpu");
        System.out.println("14. Obrisi iz korpe");
        System.out.println("15. Sadrzaj korpe");
        System.out.println("16. Dodaj u listu zelja");
        System.out.println("17. Obrisi iz liste zelja");
        System.out.println("18. Lista zelja");
        System.out.println("19. Placanje");
        System.out.println("20. Moje narudzbine");
        System.out.println("21. Sve narudzbine");
        System.out.println("22. Sve transakcije");
        System.out.println("0.  Odjava");
        System.out.print("Izbor: ");
        String izbor = sc.nextLine();

        switch (izbor) {
            case "1":  sviGradovi();       break;
            case "2":  sviKorisnici();     break;
            case "3":  kreirajGrad();      break;
            case "4":  kreirajKorisnika(); break;
            case "5":  dodajNovac();       break;
            case "6":  promeniAdresu();    break;
            case "7":  sveKategorije();    break;
            case "8":  kreirajKategoriju();break;
            case "9":  kreirajArtikal();   break;
            case "10": mojiArtikli();      break;
            case "11": promeniCenu();      break;
            case "12": postaviPopust();    break;
            case "13": dodajUKorpu();      break;
            case "14": obrisiIzKorpe();    break;
            case "15": sadrzajKorpe();     break;
            case "16": dodajUListuZelja(); break;
            case "17": obrisiIzListeZelja();break;
            case "18": listaZelja();       break;
            case "19": placanje();         break;
            case "20": mojeNarudzbine();   break;
            case "21": sveNarudzbine();    break;
            case "22": sveTransakcije();   break;
            case "0":  odjava();           break;
            default:
                System.out.println("Nepoznata opcija!");
        }
    }

    // ================================
    // AKCIJE
    // ================================

    static void prijava() {
        System.out.print("Korisnicko ime: ");
        String ki = sc.nextLine();
        System.out.print("Sifra: ");
        String s = sc.nextLine();

        String odgovor = posaljiZahtev("POST", "/korisnici/prijava",
            "korisnickoIme=" + ki + "&sifra=" + s);

        if (odgovor.startsWith("OK")) {
            String[] d = odgovor.split("\\|");
            korisnikId    = Integer.parseInt(d[1]);
            korisnickoIme = d[2];
            ime           = d[3];
            ulogovan      = true;
            System.out.println("Dobrodosli, " + ime + "!");
        } else {
            System.out.println("Greska: " + odgovor);
        }
    }

    static void odjava() {
        korisnikId    = -1;
        korisnickoIme = "";
        ime           = "";
        ulogovan      = false;
        System.out.println("Uspesno ste se odjavili.");
    }

    static void sviGradovi() {
        String odgovor = posaljiZahtev("GET", "/gradovi", "");
        prikaziOdgovor(odgovor);
    }

    static void sviKorisnici() {
        String odgovor = posaljiZahtev("GET", "/korisnici", "");
        prikaziOdgovor(odgovor);
    }

    static void kreirajGrad() {
        System.out.print("Naziv grada: ");
        String naziv = sc.nextLine();
        String odgovor = posaljiZahtev("POST", "/gradovi",
            "naziv=" + naziv);
        prikaziOdgovor(odgovor);
    }

    static void kreirajKorisnika() {
        System.out.print("Korisnicko ime: ");
        String ki = sc.nextLine();
        System.out.print("Sifra: ");
        String s = sc.nextLine();
        System.out.print("Ime: ");
        String i = sc.nextLine();
        System.out.print("Prezime: ");
        String p = sc.nextLine();
        System.out.print("Adresa: ");
        String a = sc.nextLine();
        System.out.print("Grad ID: ");
        String g = sc.nextLine();

        String odgovor = posaljiZahtev("POST", "/korisnici",
            "korisnickoIme=" + ki + "&sifra=" + s +
            "&ime=" + i + "&prezime=" + p +
            "&adresa=" + a + "&gradId=" + g);
        prikaziOdgovor(odgovor);
    }

    static void dodajNovac() {
        System.out.print("Korisnik ID: ");
        String id = sc.nextLine();
        System.out.print("Iznos: ");
        String iznos = sc.nextLine();
        String odgovor = posaljiZahtev("POST", "/korisnici/novac",
            "korisnikId=" + id + "&iznos=" + iznos);
        prikaziOdgovor(odgovor);
    }

    static void promeniAdresu() {
        System.out.print("Nova adresa: ");
        String a = sc.nextLine();
        System.out.print("Novi grad ID: ");
        String g = sc.nextLine();
        String odgovor = posaljiZahtev("PUT", "/korisnici/adresa",
            "korisnikId=" + korisnikId +
            "&adresa=" + a + "&gradId=" + g);
        prikaziOdgovor(odgovor);
    }

    static void sveKategorije() {
        String odgovor = posaljiZahtev("GET", "/kategorije", "");
        prikaziOdgovor(odgovor);
    }

    static void kreirajKategoriju() {
        System.out.print("Naziv kategorije: ");
        String naziv = sc.nextLine();
        System.out.print("Roditelj ID (0 ako nema): ");
        String rodId = sc.nextLine();
        String odgovor = posaljiZahtev("POST", "/kategorije",
            "naziv=" + naziv + "&roditeljId=" + rodId);
        prikaziOdgovor(odgovor);
    }

    static void kreirajArtikal() {
        System.out.print("Naziv: ");
        String naziv = sc.nextLine();
        System.out.print("Opis: ");
        String opis = sc.nextLine();
        System.out.print("Cena: ");
        String cena = sc.nextLine();
        System.out.print("Kategorija ID: ");
        String katId = sc.nextLine();
        String odgovor = posaljiZahtev("POST", "/artikli",
            "naziv=" + naziv + "&opis=" + opis +
            "&cena=" + cena + "&kategorijaId=" + katId +
            "&prodavacId=" + korisnikId);
        prikaziOdgovor(odgovor);
    }

    static void mojiArtikli() {
        String odgovor = posaljiZahtev("GET",
            "/artikli/moji", "korisnikId=" + korisnikId);
        prikaziOdgovor(odgovor);
    }

    static void promeniCenu() {
        System.out.print("Artikal ID: ");
        String artId = sc.nextLine();
        System.out.print("Nova cena: ");
        String cena = sc.nextLine();
        String odgovor = posaljiZahtev("PUT", "/artikli/cena",
            "artikalId=" + artId + "&cena=" + cena +
            "&korisnikId=" + korisnikId);
        prikaziOdgovor(odgovor);
    }

    static void postaviPopust() {
        System.out.print("Artikal ID: ");
        String artId = sc.nextLine();
        System.out.print("Popust (%): ");
        String popust = sc.nextLine();
        String odgovor = posaljiZahtev("PUT", "/artikli/popust",
            "artikalId=" + artId + "&popust=" + popust +
            "&korisnikId=" + korisnikId);
        prikaziOdgovor(odgovor);
    }

    static void dodajUKorpu() {
        System.out.print("Artikal ID: ");
        String artId = sc.nextLine();
        System.out.print("Kolicina: ");
        String kol = sc.nextLine();
        String odgovor = posaljiZahtev("POST", "/korpa",
            "korisnikId=" + korisnikId +
            "&artikalId=" + artId + "&kolicina=" + kol);
        prikaziOdgovor(odgovor);
    }

    static void obrisiIzKorpe() {
        System.out.print("Artikal ID: ");
        String artId = sc.nextLine();
        System.out.print("Kolicina: ");
        String kol = sc.nextLine();
        String odgovor = posaljiZahtev("DELETE", "/korpa",
            "korisnikId=" + korisnikId +
            "&artikalId=" + artId + "&kolicina=" + kol);
        prikaziOdgovor(odgovor);
    }

    static void sadrzajKorpe() {
        String odgovor = posaljiZahtev("GET", "/korpa",
            "korisnikId=" + korisnikId);
        prikaziOdgovor(odgovor);
    }

    static void dodajUListuZelja() {
        System.out.print("Artikal ID: ");
        String artId = sc.nextLine();
        String odgovor = posaljiZahtev("POST", "/listazelja",
            "korisnikId=" + korisnikId + "&artikalId=" + artId);
        prikaziOdgovor(odgovor);
    }

    static void obrisiIzListeZelja() {
        System.out.print("Artikal ID: ");
        String artId = sc.nextLine();
        String odgovor = posaljiZahtev("DELETE", "/listazelja",
            "korisnikId=" + korisnikId + "&artikalId=" + artId);
        prikaziOdgovor(odgovor);
    }

    static void listaZelja() {
        String odgovor = posaljiZahtev("GET", "/listazelja",
            "korisnikId=" + korisnikId);
        prikaziOdgovor(odgovor);
    }

    static void placanje() {
        System.out.print("Adresa dostave: ");
        String adresa = sc.nextLine();
        System.out.print("Grad ID dostave: ");
        String gradId = sc.nextLine();
        String odgovor = posaljiZahtev("POST", "/placanje",
            "korisnikId=" + korisnikId +
            "&adresa=" + adresa + "&gradId=" + gradId);
        prikaziOdgovor(odgovor);
    }

    static void mojeNarudzbine() {
        String odgovor = posaljiZahtev("GET", "/narudzbine/moje",
            "korisnikId=" + korisnikId);
        prikaziOdgovor(odgovor);
    }

    static void sveNarudzbine() {
        String odgovor = posaljiZahtev("GET", "/narudzbine", "");
        prikaziOdgovor(odgovor);
    }

    static void sveTransakcije() {
        String odgovor = posaljiZahtev("GET", "/transakcije", "");
        prikaziOdgovor(odgovor);
    }

    // ================================
    // HTTP POMOCNE METODE
    // ================================

    static String posaljiZahtev(String metod, 
            String putanja, String parametri) {
        try {
            String urlStr = serverUrl + putanja;

            // GET i DELETE parametri idu u URL
            if ((metod.equals("GET") || metod.equals("DELETE")) 
                    && !parametri.isEmpty()) {
                urlStr += "?" + parametri;
            }

            URL url = new URL(urlStr);
            HttpURLConnection con = 
                (HttpURLConnection) url.openConnection();
            con.setRequestMethod(metod);
            con.setConnectTimeout(5000);
            con.setReadTimeout(5000);

            // POST i PUT parametri idu u body
            if (metod.equals("POST") || metod.equals("PUT")) {
                con.setDoOutput(true);
                con.setRequestProperty("Content-Type",
                    "application/x-www-form-urlencoded");
                try (OutputStream os = con.getOutputStream()) {
                    os.write(parametri.getBytes());
                }
            }

            // citamo odgovor
            BufferedReader br = new BufferedReader(
                new InputStreamReader(con.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            br.close();
            return sb.toString();

        } catch (Exception e) {
            return "ERR|" + e.getMessage();
        }
    }

    static void prikaziOdgovor(String odgovor) {
        if (odgovor.startsWith("OK")) {
            String[] d = odgovor.split("\\|");
            System.out.println("Uspeh!");
            // svaki element posle OK ispisujemo u novi red
            for (int i = 1; i < d.length; i++) {
                System.out.println("  " + d[i]
                    .replace(";", " | "));
            }
        } else {
            System.out.println("Greska: " + odgovor);
        }
    }
}