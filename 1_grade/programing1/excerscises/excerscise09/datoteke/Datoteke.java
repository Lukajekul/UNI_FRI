abstract class Datoteke {
    private String ime;

    protected Datoteke(String ime) {
        this.ime = ime;
    }

    // getter 
    public String vrniIme() {
        return this.ime;
    }

    public abstract int velikost();
    public abstract String toString();
}

