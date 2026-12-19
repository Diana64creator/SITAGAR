
import javafx.scene.control.Alert;

/*
 * APLIKASI: SITAGAR
 * MATERI 1: CLASS, OBJEK, DAN METODE
 *
 * Class  : DataTambak
 * Objek  : tambak
 * Metode : tampilkanInformasi()
 */

public class Materi1FX {

    /*
     * CLASS
     * Class digunakan sebagai cetakan untuk membuat objek.
     */
    public static class DataTambak {

        String namaTambak;
        String lokasi;
        double luasHektar;
        String pemilik;

        /*
         * METHOD
         * Method digunakan untuk menampilkan informasi tambak.
         */
        public String tampilkanInformasi() {

            return "DATA TAMBAK SITAGAR\n\n"
                    + "Nama Tambak : " + namaTambak + "\n"
                    + "Lokasi      : " + lokasi + "\n"
                    + "Luas        : " + luasHektar + " hektar\n"
                    + "Pemilik     : " + pemilik;
        }
    }

    /*
     * CONTOH CLASS, OBJEK, DAN METODE
     */
    public static String contohClassObjectMethod() {

        // MEMBUAT OBJEK dari class DataTambak
        DataTambak tambak = new DataTambak();

        // Mengisi data objek
        tambak.namaTambak = "Tambak Nunkurus";
        tambak.lokasi = "Desa Nunkurus";
        tambak.luasHektar = 600.0;
        tambak.pemilik = "Stenly";

        // MEMANGGIL METHOD
        return tambak.tampilkanInformasi();
    }

    /*
     * MENAMPILKAN CONTOH MENGGUNAKAN JAVAFX
     */
    public static void tampilkanContoh() {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Materi 1 - SITAGAR");
        alert.setHeaderText("Class, Objek, dan Metode");
        alert.setContentText(contohClassObjectMethod());

        alert.showAndWait();
    }
}

