interface DataUniversitas {
    void tampilkanData();
}

class Universitas implements DataUniversitas {
    @Override
    public void tampilkanData() {
        System.out.println("Data Universitas Cianjur");
        cetak("Nama Universitas", "Universitas Suryakancana");
        cetak("Alamat", "Pasir Gede");
        cetak("Telepon", "08123-3210-3123");
        cetak("Provinsi", "Jawa Barat");
        cetak("Negara", "Indonesia");
    }

    private void cetak(String label, String nilai) {
        System.out.printf("%-17s: %s%n", label, nilai);
    }
}

public class Soal2 {
    public static void main(String[] args) {
        DataUniversitas data = new Universitas();
        data.tampilkanData();
    }
}
