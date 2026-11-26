public class Civitas {
    protected String nama;
    protected String status;

    Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    void tampilkan() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status + " Fakultas Teknik");
    }
}