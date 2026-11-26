public class Staff extends Civitas {
    private String bagian;

    Staff(String nama, String bagian) {
        super(nama, "Staff");
        this.bagian = bagian;
    }

    @Override
    void tampilkan() {
        super.tampilkan();
        System.out.println("Bagian : " + bagian);
        System.out.println("-----------------------------");
    }
}