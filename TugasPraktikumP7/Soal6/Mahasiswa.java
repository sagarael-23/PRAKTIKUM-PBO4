public class Mahasiswa extends Civitas {
    private String npm;

    Mahasiswa(String nama, String npm) {
        super(nama, "Mahasiswa");
        this.npm = npm;
    }

    @Override
    void tampilkan() {
        super.tampilkan();
        System.out.println("NPM    : " + npm);
        System.out.println("-----------------------------");
    }
}