class Kendaraan {
    public String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public void informasi() {
        System.out.println("Model : " + model);
    }
}

class Mobil extends Kendaraan {
    public String nama, jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Mobil ===");
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

class Pesawat extends Kendaraan {
    public String nama, jenis;

    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Pesawat ===");
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

class KapalLaut extends Kendaraan {
    public String nama, jenis;

    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Kapal Laut ===");
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

public class Main {
    public static void main(String[] args) {
        Kendaraan[] daftar = {
            new Mobil("Sedan", "Toyota Vios", "Darat"),
            new Pesawat("737-800", "Boeing 737", "Udara"),
            new KapalLaut("Feri", "KMP Portlink", "Laut")
        };

        for (Kendaraan k : daftar) {
            k.informasi();
            System.out.println();
        }
    }
}
