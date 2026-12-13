public class LuasSegitiga {
    static class BangunDatar {
        protected double alas;
        protected double tinggi;

        BangunDatar(double alas, double tinggi) {
            this.alas = alas;
            this.tinggi = tinggi;
        }
    }

    static class Segitiga extends BangunDatar {
        Segitiga(double alas, double tinggi) {
            super(alas, tinggi);
        }

        double hitungLuas() {
            return 0.5 * alas * tinggi;
        }

        void tampilkan() {
            System.out.println("Alas   : " + alas);
            System.out.println("Tinggi : " + tinggi);
            System.out.println("Luas segitiga : " + hitungLuas());
        }
    }

    public static void main(String[] args) {
        Segitiga segitiga = new Segitiga(10, 8);
        segitiga.tampilkan();
    }
}
