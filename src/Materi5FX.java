
import javafx.scene.control.Alert;

public class Materi5FX {

    // SUPERCLASS
    static class DataOperasional {

        protected String namaTambak;
        protected double jumlah;

        public DataOperasional(String namaTambak, double jumlah) {
            this.namaTambak = namaTambak;
            this.jumlah = jumlah;
        }

        // Method dasar
        public String tampilkanInformasi() {
            return "Data Operasional Tambak";
        }

        // 1. METHOD OVERLOADING
        // Method dengan satu parameter
        public String tampilkanInformasi(String keterangan) {
            return "Keterangan: " + keterangan;
        }

        // Method dengan dua parameter
        public String tampilkanInformasi(String keterangan, double tambahan) {
            return "Keterangan: " + keterangan
                    + "\nJumlah Tambahan: " + tambahan;
        }
    }

    // SUBCLASS DATA PRODUKSI
    static class DataProduksi extends DataOperasional {

        public DataProduksi(String namaTambak, double jumlah) {
            super(namaTambak, jumlah);
        }

        // 2. METHOD OVERRIDING
        @Override
        public String tampilkanInformasi() {
            return "DATA PRODUKSI\n"
                    + "Nama Tambak : " + namaTambak + "\n"
                    + "Jumlah Produksi : " + jumlah + " Ton";
        }
    }

    // SUBCLASS DATA PANEN
    static class DataPanen extends DataOperasional {

        public DataPanen(String namaTambak, double jumlah) {
            super(namaTambak, jumlah);
        }

        // 2. METHOD OVERRIDING
        @Override
        public String tampilkanInformasi() {
            return "DATA PANEN\n"
                    + "Nama Tambak : " + namaTambak + "\n"
                    + "Jumlah Panen : " + jumlah + " Ton";
        }
    }

    // CONTOH PENERAPAN POLYMORPHISM
    public static void contohPolymorphism() {

        // Contoh Method Overloading
        DataOperasional contoh = new DataOperasional(
                "PT TLL", 1500
        );

        String overloading =
                contoh.tampilkanInformasi("Produksi garam")
                + "\n\n"
                + contoh.tampilkanInformasi(
                        "Hasil panen", 800
                );

        // Contoh Dynamic Method Dispatch
        DataOperasional[] data = {
            new DataProduksi("PT TLL", 1500),
            new DataPanen("PT TLL", 800)
        };

        String hasil = "";

        for (DataOperasional item : data) {
            hasil += item.tampilkanInformasi() + "\n\n";
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Materi 5 - Polymorphism");
        alert.setHeaderText("Contoh Polymorphism SITAGAR");
        alert.setContentText(
                "1. METHOD OVERLOADING\n"
                + overloading
                + "\n\n2. METHOD OVERRIDING DAN "
                + "DYNAMIC METHOD DISPATCH\n\n"
                + hasil
        );
        alert.showAndWait();
    }

    public static void tampilkanContoh() {
        contohPolymorphism();
    }
}
