public class InfoProduk {
    static class Produk {
        String judul;
        String penulis;

        Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }
    }

    static class Komik extends Produk {
        Komik(String judul, String penulis) {
            super(judul, penulis);
        }

        void getInfoProduk() {
            System.out.println("Komik: " + judul + ", Penulis: " + penulis);
        }
    }

    static class Games extends Produk {
        Games(String judul, String penulis) {
            super(judul, penulis);
        }

        void getInfoProduk() {
            System.out.println("Games: " + judul + ", Penulis: " + penulis);
        }
    }

    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games games = new Games("Minecraft", "Markus Persson");

        komik.getInfoProduk();
        games.getInfoProduk();
    }
}
