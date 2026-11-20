package kafic;

import narucivanje.Pice;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Konobar {

    private String ime;
    private List<Sto> stolovi;
    private Kafic kafic;
    private Gost gost;

    public Konobar(String ime, Kafic kafic) {
        this.ime = ime;
        this.stolovi = new ArrayList<>();
        this.kafic = kafic;
    }

    public String getIme() {
        return ime;
    }

    public List<Sto> getStolovi() {
        return stolovi;
    }


    public Gost gostZaPlacanje() {

        for(Sto s : getStolovi()){

            for(Gost g : s.getGosti()){

                return g;

            }

        }

        throw new IllegalStateException("Za vasim stolom trenutno nema gostiju.");

    }

    public void prikaziStolove() {

        for(Sto s : kafic.kopijaStolova()){

            System.out.println("=====Prikaz stola=====");
            System.out.println("Gosti ovog stola su:");
            for(Gost g : s.getGosti()){

                System.out.println("Ime gosta: "+g.getIme());
                System.out.println("Prezime gosta: "+g.getPrezime());
                System.out.println("Godine gosta: "+g.getGodine());
                System.out.println("Novac gosta: "+g.getNovcanik().getKes());
                System.out.println("Novac gosta na kartici: "+g.getNovcanik().getKartica());

            };
            System.out.println("Broj ovog stola je:"+" "+s.getBrojStola());
            System.out.println("Racun stola je:"+" "+s.getRacun());

        }

    }

    public void prikaziMojeStolove() {

        if(stolovi.isEmpty()){
            System.out.println("Trenutno nemas svoj sto.");
        }else{
            for(Sto s : stolovi) {

                System.out.println(s);

            }
        }

    }

    public void proveriVreme() {


        if(stolovi.isEmpty()){
            System.out.println("Jos nemate odabrani sto, izaberite neki od slobodnih.");
        }else{

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

            for(Sto s : stolovi) {

                System.out.println("Broj stola je: "+s.getBrojStola());
                if(s.getVremePorudzbine() == null){
                    System.out.println("Za ovim stolom jos nema ni jedne porudzbine.");
                }else{
                    System.out.println("Vreme porudzbine je: "+s.getVremePorudzbine().format(formatter));
                }

            }

        }

    }

    public void castiSto(int brojStola) {

        boolean stoNadjen = false;

        for (Sto s : stolovi) {

            if (brojStola == s.getBrojStola()) {
                stoNadjen = true;

                if (s.getRacun().getNovac() <= 0) {
                    throw new IllegalStateException("Racun za stolom ne postoji trenutno, ne mozete castiti.");
                }
                s.getRacun().ocistiRacun();
                s.setVremePorudzbine(null);
                System.out.println("Uspesno si castio za stolom broj: " + s.getBrojStola());
                break;
            }

        }

        if (!stoNadjen) {
            throw new IllegalArgumentException("Ovaj sto nije pronadjen kao Vas, ne mozete castiti u ime Kafica.");
        }

    }

    // metoda koja sluzi da kada gost sedne za stolom, konobar preda meni pica i gost moze to da pogleda i poruci pice
    public void predajMeni(int n){

            Sto sto = kafic.getStoPoBroju(n);
            if(sto == null){
                throw new IllegalArgumentException("Uneli ste sto broja koji ne postoji, promenite broj u sledecem unosu.");
            }
            if(!sto.getGosti().isEmpty()){
                if(sto.getKonobar()!=null){
                    throw new IllegalStateException("Za ovim stolom je vec jedan od kolega konobara, odaberite drugi.");
                }
                stolovi.add(sto);
            }else{
                throw new IllegalStateException("Trenutno za ovim stolom nema gostiju, pa ne mozete predati meni.");
            }
            sto.setKonobar(this);

    }

    public void pregledMenijaBezAlkPica(){

        for(Pice p : kafic.getMeniPiceBezAlkoholna()){

            System.out.println("Naziv pica: "+p.getIme());
            System.out.println("Kolicina u l: "+p.getKolicina());
            System.out.println("Cena pica: "+p.getCena());
            System.out.println("================================");

        }

    }

    public void pregledMenijaAlkPica(){

        for(Pice p : kafic.getMeniPiceAlkoholna()){

            System.out.println("Naziv pica: "+p.getIme());
            System.out.println("Kolicina u l: "+p.getKolicina());
            System.out.println("Cena pica: "+p.getCena());
            System.out.println("================================");

        }


    }

    public void napustiSto(int n){

        if(stolovi.isEmpty()){
            throw new IllegalStateException("Trenutno nemate ni jedan sto.");
        }
        Sto sto = kafic.getStoPoBroju(n);
        if(sto == null){
            throw new IllegalArgumentException("Uneli ste sto broja koji ne postoji, promenite broj u sledecem unosu.");
        }
        if(!stolovi.contains(sto)){
            throw new IllegalArgumentException("Ovaj sto nije vas, ne mozete ga napustiti.");
        }
        stolovi.remove(sto);
        sto.setKonobar(null);

    }


    public boolean placenRacun(int n) {

        if(getStolovi().isEmpty()){
            throw new IllegalStateException("Nemate ni jedan sto, ne mozete proveriti racun.");
        }
        Sto sto = kafic.getStoPoBroju(n);
        if(sto == null){
            throw new IllegalArgumentException("Uneli ste sto broja koji ne postoji, promenite broj u sledecem unosu.");
        }
        if(!stolovi.contains(sto)){
            throw new IllegalArgumentException("Ovaj sto nije vas, ne mozete proveriti njegov racun.");
        }
        if(sto.getRacun().getNovac()<=0){
            System.out.println("Racun za ovaj sto"+" "+sto.getBrojStola()+" "+"je placen.");
            return true;
        }else{
            System.out.println("Racun za ovaj sto"+" "+sto.getBrojStola()+" "+"nije placen.");
            return false;
        }


    }

    public Kafic getKafic() {
        return kafic;
    }

    public Gost getGost() {
        return gost;
    }

    @Override
    public String toString() {
        return "Ime ovog konobara je: "+getIme()+" a njegovi stolovi su: "+
                stolovi.toString();
    }
}
