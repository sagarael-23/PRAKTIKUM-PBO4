public class Mobil {
    String merk;
    String warna;

    void tampilkan() {
        System.out.println("Merk  : " + merk);
        System.out.println("Warna : " + warna);
        System.out.println("------------------");
    }

    public static void main(String[] args) {
        Mobil m1 = new Mobil();
        m1.merk = "Toyota";
        m1.warna = "Merah";

        Mobil m2 = new Mobil();
        m2.merk = "Honda";
        m2.warna = "Hitam";

        m1.tampilkan();
        m2.tampilkan();
    }
}