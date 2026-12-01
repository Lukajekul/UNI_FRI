public class Knjiznica {
    public Knjiznica() {
        private int stClanov;
        private int stNaslovov;
        private int stIzvodovNaNaslov;
        private boolean[][] imaClanNaslov;
        private int[] posojeniIzvodiNaslovov;
    }

        public Knjiznica(int stClanov,int stNaslovov, int stIzvodovNaNaslov) {
            this.stClanov = stClanov;
            this.stNaslovov = stNaslovov;
            this.stIzvodovNaNaslov = stIzvodovNaNaslov;
            this.imaClanNaslov = new boolean[stClanov][stNaslovov];
            this.posojeniIzvodiNaslovov = new int[stNaslovov];
        }

        public boolean posodi (int clan, int naslov) {

        }
}