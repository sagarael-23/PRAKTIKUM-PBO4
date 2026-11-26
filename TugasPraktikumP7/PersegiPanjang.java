public class PersegiPanjang {

    static int hitungKeliling(int panjang, int lebar) {
        int keliling = 2 * (panjang + lebar);
        return keliling;
    }

    public static void main(String[] args) {
        int p = 10;
        int l = 5;

        int hasil = hitungKeliling(p, l);

        System.out.println("Panjang  : " + p);
        System.out.println("Lebar    : " + l);
        System.out.println("Keliling : " + hasil);
    }
}