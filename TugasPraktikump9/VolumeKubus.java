public class VolumeKubus {
    static class Kubus {
        private double sisi;

        public void setSisi(double sisi) {
            this.sisi = sisi;
        }

        public double getSisi() {
            return sisi;
        }

        public double hitungVolume() {
            return sisi * sisi * sisi;
        }
    }

    public static void main(String[] args) {
        Kubus kubus = new Kubus();
        kubus.setSisi(5);

        System.out.println("Sisi kubus   : " + kubus.getSisi());
        System.out.println("Volume kubus : " + kubus.hitungVolume());
    }
}
