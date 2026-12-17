public class Soal5 {
    static class Produk {
        protected String judul;
        protected String penulis;

        Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }

        public void setJudul(String judul) {
            this.judul = judul;
        }

        public String getJudul() {
            return judul;
        }

        public void setPenulis(String penulis) {
            this.penulis = penulis;
        }

        public String getPenulis() {
            return penulis;
        }

        public String getInfoProduk() {
            return "Judul: " + judul + ", Penulis: " + penulis;
        }
    }

    static class Komik extends Produk {
        private int jumlahHalaman;

        Komik(int jumlahHalaman, String judul, String penulis) {
            super(judul, penulis);
            this.jumlahHalaman = jumlahHalaman;
        }

        @Override
        public String getInfoProduk() {
            return "Komik -> Judul: " + judul + ", Penulis: " + penulis
                    + ", Jumlah halaman: " + jumlahHalaman;
        }
    }

    static class Games extends Produk {
        private int waktuMain;

        Games(int waktuMain, String judul, String penulis) {
            super(judul, penulis);
            this.waktuMain = waktuMain;
        }

        @Override
        public String getInfoProduk() {
            return "Games -> Judul: " + judul + ", Penulis: " + penulis
                    + ", Waktu main: " + waktuMain + " jam";
        }
    }

    public static void main(String[] args) {
        Komik komik = new Komik(200, "Naruto", "Masashi Kishimoto");
        Games games = new Games(50, "Uncharted", "Neil Druckmann");

        System.out.println(komik.getInfoProduk());
        System.out.println(games.getInfoProduk());

        komik.setJudul("Boruto");
        System.out.println("Judul komik baru: " + komik.getJudul());
    }
}
