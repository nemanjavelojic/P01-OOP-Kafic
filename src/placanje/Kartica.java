package placanje;

import kafic.Gost;

public class Kartica implements NacinPlacanja {

    private int novac;
    private Gost gost;

    public Kartica(int novac) {
        this.novac = novac;
    }

    @Override
    public void plati() {

        proveraStola();

        if(gost.getVrednostRacuna() == 0){
            throw new IllegalStateException("Nemate sta da platite, racun je 0 rsd.");
        }

        int placanje = this.novac - gost.getVrednostRacuna();

        this.novac = placanje;

        gost.getSto().getRacun().sacuvajUFajl(gost.getSto().getBrojStola(), "Kartica");

        gost.getSto().getRacun().ocistiRacun();
        gost.getSto().setVremePorudzbine(null);
    }

    public void proveraStola(){

        if(gost.getSto() == null){
            throw new IllegalStateException("Trenutno gost nije ni za jednim stolom, racun nije aktivan.");
        }

    }

    public int getNovac() {
        return novac;
    }

    public Gost getGost() {
        return gost;
    }

    public void setGost(Gost gost) {
        this.gost = gost;
    }
}
