
import javafx.scene.control.Alert;

/*
 * APLIKASI: SITAGAR
 * MATERI 3:
 * ACCESS MODIFIER (ENCAPSULATION)
 * GETTER DAN SETTER
 */

public class Materi3FX {

    // CLASS DATA TAMBAK
    public static class DataTambak {

        /*
         * ACCESS MODIFIER PRIVATE
         * Atribut tidak dapat diakses langsung
         * dari luar class.
         */
        private int id;
        private String namaTambak;
        private String lokasi;
        private double luasHektar;
        private String pemilik;

        // CONSTRUCTOR
        public DataTambak(int id, String namaTambak,
                          String lokasi, double luasHektar,
                          String pemilik) {

            this.id = id;
            setNamaTambak(namaTambak);
            setLokasi(lokasi);
            setLuasHektar(luasHektar);
            setPemilik(pemilik);
        }

        // GETTER ID
        public int getId() {
            return id;
        }

        // SETTER ID
        public void setId(int id) {
            this.id = id;
        }

        // GETTER NAMA TAMBAK
        public String getNamaTambak() {
            return namaTambak;
        }

        // SETTER NAMA TAMBAK
        public void setNamaTambak(String namaTambak) {
            this.namaTambak = namaTambak;
        }

        // GETTER LOKASI
        public String getLokasi() {
            return lokasi;
        }

        // SETTER LOKASI
        public void setLokasi(String lokasi) {
            this.lokasi = lokasi;
        }

        // GETTER LUAS HEKTAR
        public double getLuasHektar() {
            return luasHektar;
        }

        // SETTER LUAS HEKTAR
        public void setLuasHektar(double luasHektar) {
            if (luasHektar >= 0) {
                this.luasHektar = luasHektar;
            }
        }

        // GETTER PEMILIK
        public String getPemilik() {
            return pemilik;
        }

        // SETTER PEMILIK
        public void setPemilik(String pemilik) {
            this.pemilik = pemilik;
        }

        // METHOD MENAMPILKAN INFORMASI
        public String tampilkanInformasi() {

            return "ID          : " + getId() + "\n"
                    + "Nama Tambak : " + getNamaTambak() + "\n"
                    + "Lokasi      : " + getLokasi() + "\n"
                    + "Luas        : " + getLuasHektar()
                    + " hektar\n"
                    + "Pemilik     : " + getPemilik();
        }
    }

    // CONTOH PENERAPAN ENCAPSULATION
    public static String contohEncapsulation() {

        // MEMBUAT OBJECT
        DataTambak tambak = new DataTambak(
                1,
                "Tambak Nunkurus",
                "Desa Nunkurus",
                600.0,
                "Stenly"
        );

        // MENGUBAH DATA MELALUI SETTER
        tambak.setNamaTambak("Tambak Garam Nunkurus");
        tambak.setLokasi("Desa Nunkurus");
        tambak.setLuasHektar(600.0);
        tambak.setPemilik("Stenly");

        // MENGAMBIL DATA MELALUI GETTER
        return "HASIL ENCAPSULATION SITAGAR\n\n"
                + tambak.tampilkanInformasi();
    }

    // MENAMPILKAN HASIL MENGGUNAKAN JAVAFX
    public static void tampilkanContoh() {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Materi 3 - SITAGAR");
        alert.setHeaderText(
                "Access Modifier, Getter dan Setter"
        );
        alert.setContentText(contohEncapsulation());

        alert.showAndWait();
    }
}

