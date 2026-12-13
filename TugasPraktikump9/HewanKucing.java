public class HewanKucing {
    static class Hewan {
        String nama;

        void makan() {
            System.out.println(nama + " sedang makan");
        }
    }

    static class Kucing extends Hewan {
        String display() {
            return nama;
        }
    }

    public static void main(String[] args) {
        Kucing kucing = new Kucing();
        kucing.nama = "Milo";

        System.out.println("Nama hewan: " + kucing.display());
        kucing.makan();
    }
}
