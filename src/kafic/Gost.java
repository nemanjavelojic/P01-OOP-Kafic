package kafic;

import placanje.NacinPlacanja;
import placanje.Novcanik;
import narucivanje.Pice;

import java.time.LocalDateTime;
import java.util.List;

public class Gost {

    private String ime;
    private String prezime;
    private int godine;
    private Novcanik novcanik;
    private Sto sto;

    public Gost(String ime, String prezime, int godine, Novcanik novcanik) {
        this.ime = ime;
        this.prezime = prezime;
        this.godine = godine;
        this.novcanik = novcanik;
    }

    public String getIme() {
        return ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public int getGodine() {
        return godine;
    }

    public Sto getSto() {
        return sto;
    }

    public void setSto(Sto sto) {
        this.sto = sto;
    }

    public Novcanik getNovcanik() {
        return novcanik;
    }

    public void naruciPice(int izborOT, int n) {

        proveraStolaIKonobara();

        List<Pice> bezAlkoholnaPica;
        List<Pice> alkoholnaPica;

        bezAlkoholnaPica = getSto().getKonobar().getKafic().getMeniPiceBezAlkoholna();
        alkoholnaPica = getSto().getKonobar().getKafic().getMeniPiceAlkoholna();

        Pice pice = null;

        if (izborOT == 1) {
            if (n <= 0 || n > bezAlkoholnaPica.size()) {
                throw new IllegalArgumentException("Pice pod tim brojem ne postoji u meniju.");
            }
            pice = bezAlkoholnaPica.get(n - 1);
        } else if (izborOT == 2) {
            if (n <= 0 || n > alkoholnaPica.size()) {
                throw new IllegalArgumentException("Pice pod tim brojem ne postoji u meniju.");
            }
            pice = alkoholnaPica.get(n - 1);
        } else {
            throw new IllegalArgumentException("Niste uneli pravi broj (1) ili (2)");
        }

        if (pice.piceZaOdrasle() && getGodine() < 18) {
            throw new IllegalStateException("Ne mozete naruciti alkoholno pice nemate dovoljno godina(18+)");
        }

        if (getNovcanik().getKes().getNovac() < pice.getCena() + getVrednostRacuna()
                && getNovcanik().getKartica().getNovac() < pice.getCena() + getVrednostRacuna()) {
            throw new IllegalStateException("Nemate dovoljno novca u kesu, a ni na kartici.");
        }

        if (getSto().getRacun().getListaPica().isEmpty()) {
            getSto().setVremePorudzbine(LocalDateTime.now());
        }
        getSto().dodajNaRacun(pice);


}


    public int getVrednostRacuna() {

        Sto s = getSto();

        int vrednostRacuna;

        if(s == null) {
            throw new IllegalStateException("Racun nije aktivan jer sto ne postoji.");
        }
        vrednostRacuna = s.getRacun().getNovac();

        return vrednostRacuna;

    }

    public void platiRacun(NacinPlacanja nacinPlacanja, String naziv) {

        if (sto == null) {
            throw new IllegalStateException("Trenutno gost nije ni za jednim stolom, racun nije aktivan");
        }

        if (getVrednostRacuna() == 0) {
            throw new IllegalStateException("Nemate sta da platite, racun je 0 rsd.");
        }

        nacinPlacanja.plati(getVrednostRacuna());

        sto.zatvoriRacun(naziv);

    }


    public void proveraStolaIKonobara(){
        if(getSto() == null){
            throw new IllegalStateException("Prvo izaberite sto.");
        }
        if(getSto().getKonobar()==null){
            throw new IllegalStateException("Sacekajte da konobar donese meni.");
        }
    }

    public void pregledajMeniBezAlkPica() {

        proveraStolaIKonobara();
        getSto().getKonobar().pregledMenijaBezAlkPica();

    }

    public void pregledajMeniAlkPica() {

        proveraStolaIKonobara();
        getSto().getKonobar().pregledMenijaAlkPica();

    }


    @Override
    public String toString() {
        return "Ime: " + ime + " Prezime: " + prezime;
    }

}
