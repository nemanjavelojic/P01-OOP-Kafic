package narucivanje;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Racun {

    private int novac;
    private List<Pice> listaPica;

    public Racun() {
        this.novac = 0;
        this.listaPica = new ArrayList<>();
    }

    public void ocistiRacun(){

        this.novac = 0;
        listaPica.clear();

    }

    public void sacuvajUFajl(int brojStola, String nacinPlacanja) {

        LocalDateTime sada = LocalDateTime.now();
        DateTimeFormatter zaIspis = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        DateTimeFormatter zaIme = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

        new File("racuni").mkdirs();
        String putanja = "racuni/racun_sto" + brojStola + "_" + sada.format(zaIme) + ".txt";

        try (PrintWriter pw = new PrintWriter(new FileWriter(putanja))) {

            pw.println("Kafic Vela");
            pw.println("Sto: " + brojStola);
            pw.println("Vreme: " + sada.format(zaIspis));
            pw.println("-------------------");

            for (Pice p : listaPica) {
                pw.println(p.getIme() + " - " + p.getCena() + " rsd");
            }

            pw.println("-------------------");
            pw.println("Ukupno: " + novac + " rsd");

            pw.println("-------------------");
            pw.println("Ukupno: " + novac + " rsd");
            pw.println("Placeno: " + nacinPlacanja);

        } catch (IOException e) {
            System.out.println("Racun nije sacuvan u fajl: " + e.getMessage());
        }
    }

    public int getNovac() {
        return novac;
    }
    public void dodajNovac(int novac) {
        this.novac += novac;
    }

    public List<Pice> getListaPica() {
        return listaPica;
    }

}
