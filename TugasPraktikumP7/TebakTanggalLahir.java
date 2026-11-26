import java.util.Scanner;

public class TebakTanggalLahir {

    static int hitungTrik(int bulan, int tanggal) {
        int hasil = bulan * 2;
        hasil = hasil + 5;
        hasil = hasil * 50;
        hasil = hasil + tanggal;
        hasil = hasil - 250;
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bulan lahir (1-12) : ");
        int bulan = input.nextInt();

        System.out.print("Masukkan tanggal lahir      : ");
        int tanggal = input.nextInt();

        int hasil = hitungTrik(bulan, tanggal);

        System.out.println("Hasil akhir = " + hasil);
        System.out.println("Artinya bulan " + (hasil / 100) + " tanggal " + (hasil % 100));
    }
}