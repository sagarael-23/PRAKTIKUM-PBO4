public class SumpahPemuda {

    SumpahPemuda() {
        System.out.println("Kami putra dan putri Indonesia");
    }

    void sumpahPertama() {
        System.out.println("Mengaku bertumpah darah yang satu, tanah air Indonesia.");
    }

    void sumpahKedua() {
        System.out.println("Mengaku berbangsa yang satu, bangsa Indonesia.");
    }

    void sumpahKetiga() {
        System.out.println("Menjunjung bahasa persatuan, bahasa Indonesia.");
    }

    public static void main(String[] args) {
        SumpahPemuda sp = new SumpahPemuda(); 
        sp.sumpahPertama();
        sp.sumpahKedua();
        sp.sumpahKetiga();
    }
}