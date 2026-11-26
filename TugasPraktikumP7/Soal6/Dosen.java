public class Dosen extends Civitas {
    private String nidn;

    Dosen(String nama, String nidn) {
        super(nama, "Dosen");
        this.nidn = nidn;
    }

    @Override
    void tampilkan() {
        super.tampilkan();
        System.out.println("NIDN   : " + nidn);
        System.out.println("-----------------------------");
    }
}