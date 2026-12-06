public class Tocka {
    double x;
    double y;

    public Tocka(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double vrniX() {
        return this.x;
    }

    public double vrniY() {
        return this.y;
    }

    public String toString() {
        return String.format("(%.2f, %.2f)", this.x, this.y);
    }

    public static Tocka izhodisce() {
        Tocka tocka = new Tocka(0, 0);
        return tocka;
    }

    public double razdalja(Tocka t) {
        double distance = Math.sqrt(Math.pow(t.x - this.x, 2) + Math.pow(t.y - this.y, 2));
        return distance;
    }

    public double razdaljaOdIzhodisca() {
        double distance = Math.sqrt(Math.pow(this.x, 2) + Math.pow(this.y, 2));
        return distance;
    }
}
