
import javafx.scene.control.Alert;

/*
 * APLIKASI: SITAGAR
 * MATERI 4:
 * INHERITANCE (PEWARISAN)
 * SUPERCLASS, SUBCLASS, DAN OVERRIDING
 */

public class Materi4FX {

    /*
     * SUPERCLASS
     * Class induk untuk data operasional.
     */
    public static class DataOperasional {

        protected int id;
        protected String tanggal;
        protected String keterangan;

        public DataOperasional(int id, String tanggal,
                               String keterangan) {
            this.id = id;
            this.tanggal = tanggal;
            this.keterangan = keterangan;
        }

        // METHOD YANG AKAN DI-OVERRIDE
        public String tampilkanInformasi() {
            return "Data Operasional\n"
                    + "ID         : " + id + "\n"
                    + "Tanggal    : " + tanggal + "\n"
                    + "Keterangan : " + keterangan;
        }
    }

    /*
     * SUBCLASS PERTAMA
     * Mewarisi class DataOperasional.
     */
    public static class DataTambak extends DataOperasional {

        private String namaTambak;
        private String lokasi;
        private double luasHektar;

        public DataTambak(int id, String tanggal,
                          String keterangan, String namaTambak,
                          String lokasi, double luasHektar) {

            super(id, tanggal, keterangan);

            this.namaTambak = namaTambak;
            this.lokasi = lokasi;
            this.luasHektar = luasHektar;
        }

        // OVERRIDING
        @Override
        public String tampilkanInformasi() {

            return "DATA TAMBAK\n"
                    + "ID          : " + id + "\n"
                    + "Tanggal     : " + tanggal + "\n"
                    + "Nama Tambak : " + namaTambak + "\n"
                    + "Lokasi      : " + lokasi + "\n"
                    + "Luas        : " + luasHektar + " hektar\n"
                    + "Keterangan  : " + keterangan;
        }
    }

    /*
     * SUBCLASS KEDUA
     * Mewarisi class DataOperasional.
     */
    public static class DataPanen extends DataOperasional {

        private String namaTambak;
        private double jumlah;

        public DataPanen(int id, String tanggal,
                         String keterangan, String namaTambak,
                         double jumlah) {

            super(id, tanggal, keterangan);

            this.namaTambak = namaTambak;
            this.jumlah = jumlah;
        }

        // OVERRIDING
        @Override
        public String tampilkanInformasi() {

            return "DATA PANEN\n"
                    + "ID         : " + id + "\n"
                    + "Tanggal    : " + tanggal + "\n"
                    + "Nama Tambak: " + namaTambak + "\n"
                    + "Jumlah     : " + jumlah + " Kg\n"
                    + "Keterangan : " + keterangan;
        }
    }

    /*
     * CONTOH PENERAPAN INHERITANCE
     */
    public static String contohInheritance() {

        DataTambak tambak = new DataTambak(
                1,
                "2026-12-07",
                "Tambak garam aktif",
                "Tambak Nunkurus",
                "Desa Nunkurus",
                600.0
        );

        DataPanen panen = new DataPanen(
                1,
                "2026-12-07",
                "Hasil panen garam",
                "Tambak Nunkurus",
                5000.0
        );

        return "SUPERCLASS: DataOperasional\n"
                + "SUBCLASS: DataTambak dan DataPanen\n\n"
                + tambak.tampilkanInformasi()
                + "\n\n"
                + panen.tampilkanInformasi();
    }

    // MENAMPILKAN HASIL MENGGUNAKAN JAVAFX
    public static void tampilkanContoh() {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Materi 4 - SITAGAR");
        alert.setHeaderText(
                "Inheritance, Superclass, Subclass, dan Overriding"
        );
        alert.setContentText(contohInheritance());

        alert.showAndWait();
    }
}

