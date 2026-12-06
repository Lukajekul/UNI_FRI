public class Premica {
    double k;
    double n;
    double x;
    double y;

    public Premica(double k, double n) {
        this.k = k;
        this.n = n;
    }

    public double vrniK() {
        return this.k;
    }

    public double vrniN() {
        return this.n;
    }

    public String toString() {
        return String.format("y = %.2f x + %.2f", this.k, this.n);
    }

    public Tocka tockaPriX(double x) {
        return new Tocka(x, this.k * x + this.n);
    }

    public static Premica skoziTocko(double k, Tocka t) {
        double n2 = t.y - k*t.x;
        Premica premica = new Premica(k, n2);
        return premica;
    }

    public Premica vzporednica(Tocka t) {
        double n2 = t.y - this.k*t.x;
        Premica premica = new Premica(k, n2);
        return premica;
    }

    public Premica pravokotnica(Tocka t) {
        double k2 = -1 / this.k;
        double n2 = t.y - k2 * t.x;
        return new Premica(k2, n2);
    }

    public Tocka presecisce(Premica p, double epsilon) {
        if (Math.abs(this.k - p.k) < epsilon) {
            return null;
        }
        double tx = (p.n - this.n) / (this.k - p.k);
        double ty = this.k * tx + this.n;
        Tocka tocka = new Tocka(tx, ty);
        return tocka;
    }

    public Tocka projekcija(Tocka t) {
        double x = (t.x + this.k * (t.y - this.n)) / (1 + this.k * this.k);
        double y = this.k * x + this.n;
        return new Tocka(x, y);
    }

    public double razdalja(Tocka t) {
        return Math.abs(this.k * t.x - t.y + this.n) / Math.sqrt(1 + this.k * this.k);
    }

    public double razdaljaOdIzhodisca() {
        return this.razdalja(Tocka.izhodisce());
    }

    public double razdalja(double n) {
        return Math.abs(this.n - n) / Math.sqrt(1 + this.k * this.k);
    }
}
