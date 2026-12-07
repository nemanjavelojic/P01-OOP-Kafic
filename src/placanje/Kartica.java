package placanje;

public class Kartica implements NacinPlacanja {

    private int novac;

    public Kartica(int novac) {
        this.novac = novac;
    }

    @Override
    public void plati(int iznos) {

        if(novac < iznos){
            throw new IllegalStateException("Nemate dovoljno novca na kartici.");
        }
        novac -= iznos;

    }


    public int getNovac() {
        return novac;
    }

}
