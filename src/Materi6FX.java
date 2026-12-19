
import javafx.scene.control.Alert;

public class Materi6FX {

    // Abstract class
    abstract static class DataTambak {

        protected String namaTambak;

        public DataTambak(String namaTambak) {
            this.namaTambak = namaTambak;
        }

        // Abstract method
        public abstract String hitungHasil();
    }

    // Interface
    interface InformasiTambak {
        String tampilkanInformasi();
    }

    // Subclass DataProduksi
    static class DataProduksi extends DataTambak
            implements InformasiTambak {

        private double jumlahProduksi;

        public DataProduksi(String namaTambak, double jumlahProduksi) {
            super(namaTambak);
            this.jumlahProduksi = jumlahProduksi;
        }

        @Override
        public String hitungHasil() {
            return "Jumlah produksi: " + jumlahProduksi + " Kg";
        }

        @Override
        public String tampilkanInformasi() {
            return "DATA PRODUKSI\n"
                    + "Nama Tambak: " + namaTambak + "\n"
                    + hitungHasil();
        }
    }

    // Subclass DataPanen
    static class DataPanen extends DataTambak
            implements InformasiTambak {

        private double jumlahPanen;

        public DataPanen(String namaTambak, double jumlahPanen) {
            super(namaTambak);
            this.jumlahPanen = jumlahPanen;
        }

        @Override
        public String hitungHasil() {
            return "Jumlah panen: " + jumlahPanen + " Kg";
        }

        @Override
        public String tampilkanInformasi() {
            return "DATA PANEN\n"
                    + "Nama Tambak: " + namaTambak + "\n"
                    + hitungHasil();
        }
    }

    // Contoh penerapan abstraction
    public static void contohAbstraction() {

        InformasiTambak produksi =
                new DataProduksi("Tambak Nunkurus", 1500);

        InformasiTambak panen =
                new DataPanen("Tambak Bipolo", 800);

        String hasil = produksi.tampilkanInformasi()
                + "\n\n"
                + panen.tampilkanInformasi();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Materi 6 - Abstraction");
        alert.setHeaderText("Contoh Abstraction SITAGAR");
        alert.setContentText(hasil);
        alert.showAndWait();
    }

    public static void tampilkanContoh() {
        contohAbstraction();
    }
}

