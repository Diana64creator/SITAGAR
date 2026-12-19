
import javafx.scene.control.Alert;

/*
 * APLIKASI: SITAGAR
 * MATERI 2: CONSTRUCTOR TANPA DAN DENGAN PARAMETER
 */

public class Materi2FX {

    // CLASS DATA TAMBAK
    public static class DataTambak {

        private int id;
        private String namaTambak;
        private String lokasi;
        private double luasHektar;
        private String pemilik;

        // CONSTRUCTOR TANPA PARAMETER
        public DataTambak() {
            this.id = 0;
            this.namaTambak = "Belum diisi";
            this.lokasi = "Belum diisi";
            this.luasHektar = 0;
            this.pemilik = "Belum diisi";
        }

        // CONSTRUCTOR DENGAN PARAMETER
        public DataTambak(int id, String namaTambak,
                          String lokasi, double luasHektar,
                          String pemilik) {

            this.id = id;
            this.namaTambak = namaTambak;
            this.lokasi = lokasi;
            this.luasHektar = luasHektar;
            this.pemilik = pemilik;
        }

        // METHOD UNTUK MENAMPILKAN DATA
        public String tampilkanInformasi() {

            return "ID          : " + id + "\n"
                    + "Nama Tambak : " + namaTambak + "\n"
                    + "Lokasi      : " + lokasi + "\n"
                    + "Luas        : " + luasHektar + " hektar\n"
                    + "Pemilik     : " + pemilik;
        }
    }

    // CONTOH PENERAPAN CONSTRUCTOR
    public static String contohConstructor() {

        // OBJECT MENGGUNAKAN CONSTRUCTOR TANPA PARAMETER
        DataTambak tambak1 = new DataTambak();

        // OBJECT MENGGUNAKAN CONSTRUCTOR DENGAN PARAMETER
        DataTambak tambak2 = new DataTambak(
                1,
                "Tambak Nunkurus",
                "Desa Nunkurus",
                600.0,
                "Stenly"
        );

        return "CONSTRUCTOR TANPA PARAMETER\n\n"
                + tambak1.tampilkanInformasi()
                + "\n\n"
                + "CONSTRUCTOR DENGAN PARAMETER\n\n"
                + tambak2.tampilkanInformasi();
    }

    // MENAMPILKAN HASIL MENGGUNAKAN JAVAFX
    public static void tampilkanContoh() {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Materi 2 - SITAGAR");
        alert.setHeaderText(
                "Constructor Tanpa dan Dengan Parameter"
        );
        alert.setContentText(contohConstructor());

        alert.showAndWait();
    }
}
