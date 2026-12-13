public class MacamHewan {
    static class Hewan {
        protected String jenis;
        protected String contoh;

        Hewan(String jenis, String contoh) {
            this.jenis = jenis;
            this.contoh = contoh;
        }

        void tampilJenis() {
            System.out.println("- " + jenis);
        }

        void tampilContoh() {
            System.out.println("- " + jenis + ": " + contoh + ", dll");
        }
    }

    static class BerkakiDua extends Hewan {
        BerkakiDua() {
            super("hewan berkaki dua", "kangguru, ayam, bebek");
        }
    }

    static class BerkakiEnam extends Hewan {
        BerkakiEnam() {
            super("hewan berkaki enam", "capung, nyamuk, kupu-kupu");
        }
    }

    static class BerkakiEmpat extends Hewan {
        BerkakiEmpat() {
            super("hewan berkaki empat", "kucing, anjing, kuda");
        }
    }

    static class BerkakiDelapan extends Hewan {
        BerkakiDelapan() {
            super("hewan berkaki delapan", "kepiting, belalang, laba-laba");
        }
    }

    public static void main(String[] args) {
        Hewan[] daftar = {new BerkakiDua(), new BerkakiEnam(), new BerkakiEmpat(), new BerkakiDelapan()};

        System.out.println("Macam-macam hewan:");
        for (Hewan h : daftar) {
            h.tampilJenis();
        }

        System.out.println("Contoh hewan:");
        for (Hewan h : daftar) {
            h.tampilContoh();
        }
    }
}
