import java.util.Scanner;

public class DataMahasiswa {
    String nama;
    String npm;
    String kelas;

    void setData(String nama, String npm, String kelas) {
        this.nama = nama;   
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampilkan() {
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama  : ");
        String nama = input.nextLine();
        System.out.print("Masukkan NPM   : ");
        String npm = input.nextLine();
        System.out.print("Masukkan kelas : ");
        String kelas = input.nextLine();

        DataMahasiswa mhs = new DataMahasiswa();
        mhs.setData(nama, npm, kelas);

        System.out.println();
        System.out.println("=== Data Mahasiswa ===");
        mhs.tampilkan();
    }
}