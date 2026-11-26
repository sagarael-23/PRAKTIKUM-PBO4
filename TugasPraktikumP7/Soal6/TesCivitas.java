public class TesCivitas {
    public static void main(String[] args) {
        Dosen d = new Dosen("Angga Sinaga", "0412345678");
        Mahasiswa m = new Mahasiswa("Maman Simatupang", "2410001");
        Staff s = new Staff("Surili", "Tata Usaha");

        d.tampilkan();
        m.tampilkan();
        s.tampilkan();
    }
}