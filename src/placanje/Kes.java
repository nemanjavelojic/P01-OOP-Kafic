package placanje;

public class Kes implements NacinPlacanja {

    private int novac;

    public Kes(int novac) {
        this.novac = novac;
    }

    @Override
    public void plati(int iznos) {

        if(novac < iznos){
            throw new IllegalStateException("Nemate dovoljno kesa.");
        }
        novac -= iznos;

    }

    public int getNovac() {
        return novac;
    }

}
