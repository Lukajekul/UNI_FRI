public class BesedilnaDatoteka extends Datoteke {
    private int stZnakov;

    public BesedilnaDatoteka(String ime, int stZnakov) {
        super(ime);
        this.stZnakov = stZnakov;
    }

    @Override
    public int velikost() {
        return this.stZnakov;
    }

    @Override
    public String toString() {
        return String.format("%s [d %d]",this.vrniIme(), this.stZnakov);
    }
}