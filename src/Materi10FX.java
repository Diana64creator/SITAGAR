
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Materi10FX {

    // MODEL DATA TAMBAK
    public static class DataTambak {

        private int id;
        private String namaTambak;
        private String lokasi;
        private double luas;
        private String pemilik;

        public DataTambak(
                int id,
                String namaTambak,
                String lokasi,
                double luas,
                String pemilik) {

            this.id = id;
            this.namaTambak = namaTambak;
            this.lokasi = lokasi;
            this.luas = luas;
            this.pemilik = pemilik;
        }

        public int getId() {
            return id;
        }

        public String getNamaTambak() {
            return namaTambak;
        }

        public String getLokasi() {
            return lokasi;
        }

        public double getLuas() {
            return luas;
        }

        public String getPemilik() {
            return pemilik;
        }
    }

    private static ObservableList<DataTambak> daftarTambak =
            FXCollections.observableArrayList();

    private static TableView<DataTambak> tabel;

    // MENAMPILKAN CONTOH MATERI 10
    public static void tampilkanContoh() {

        Stage stage = new Stage();

        Label judul = new Label("DATA TAMBAK");

        judul.setStyle(
                "-fx-font-size: 22px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: #142D46;"
        );

        Label subjudul = new Label(
                "Informasi tambak garam"
        );

        subjudul.setStyle(
                "-fx-font-size: 13px;"
                + "-fx-text-fill: #64748B;"
        );

        // INFORMASI TAMBAK
        Label nama = new Label("PT TLL");
        nama.setStyle(
                "-fx-font-size: 20px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: #142D46;"
        );

        Label lokasi = new Label("Desa Nunkurus");
        Label luas = new Label("600 Hektar");
        Label pemilik = new Label("Pemilik: Stenly");

        lokasi.setStyle("-fx-text-fill: #475569;");
        luas.setStyle("-fx-text-fill: #475569;");
        pemilik.setStyle("-fx-text-fill: #475569;");

        VBox informasi = new VBox(
                8,
                nama,
                lokasi,
                luas,
                pemilik
        );

        informasi.setPadding(new Insets(18));

        informasi.setStyle(
                "-fx-background-color: #EAF1F7;"
                + "-fx-background-radius: 10;"
                + "-fx-border-color: #D5E2EF;"
                + "-fx-border-radius: 10;"
        );

        // MEMBUAT TABEL
        tabel = new TableView<>();

        TableColumn<DataTambak, Integer> kolomId =
                new TableColumn<>("ID");

        kolomId.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        TableColumn<DataTambak, String> kolomNama =
                new TableColumn<>("Nama Tambak");

        kolomNama.setCellValueFactory(
                new PropertyValueFactory<>("namaTambak")
        );

        TableColumn<DataTambak, String> kolomLokasi =
                new TableColumn<>("Lokasi");

        kolomLokasi.setCellValueFactory(
                new PropertyValueFactory<>("lokasi")
        );

        TableColumn<DataTambak, Double> kolomLuas =
                new TableColumn<>("Luas (Hektar)");

        kolomLuas.setCellValueFactory(
                new PropertyValueFactory<>("luas")
        );

        TableColumn<DataTambak, String> kolomPemilik =
                new TableColumn<>("Pemilik");

        kolomPemilik.setCellValueFactory(
                new PropertyValueFactory<>("pemilik")
        );

        tabel.getColumns().addAll(
                kolomId,
                kolomNama,
                kolomLokasi,
                kolomLuas,
                kolomPemilik
        );

        tabel.setItems(daftarTambak);

        tabel.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS
        );

        tabel.setPrefHeight(300);

        // KETERANGAN INFORMASI
        Label keteranganInfo = new Label(
                "Data tambak ini merupakan data tetap objek studi kasus. "
                + "Pengelolaan produksi, panen, stok, penjualan, "
                + "dan keuangan mengacu pada tambak PT TLL."
        );

        keteranganInfo.setWrapText(true);

        keteranganInfo.setStyle(
                "-fx-font-size: 12px;"
                + "-fx-text-fill: #475569;"
                + "-fx-background-color: #FFFFFF;"
                + "-fx-padding: 12;"
                + "-fx-background-radius: 8;"
        );

        // TAMPILAN UTAMA
        VBox root = new VBox(
                15,
                judul,
                subjudul,
                informasi,
                new Label("Daftar Data Tambak"),
                tabel,
                keteranganInfo
        );

        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #F4F7FB;");

        Scene scene = new Scene(root, 1000, 600);

        stage.setTitle("SITAGAR - Data Tambak Studi Kasus");
        stage.setScene(scene);

        // MEMBACA DATA DARI DATABASE
        tampilkanData();

        stage.show();
    }

    // READ: MENGAMBIL DATA PT TLL DARI MYSQL
    private static void tampilkanData() {

        daftarTambak.clear();

        String sql =
                "SELECT id, nama_tambak, lokasi, "
                + "luas_hektar, pemilik "
                + "FROM tbltambak "
                + "WHERE nama_tambak = ? AND lokasi = ? "
                + "ORDER BY id ASC LIMIT 1";

        try {
            Connection koneksi = Koneksi.getKoneksi();

            if (koneksi == null) {
                tampilkanPesan(
                        "Koneksi Gagal",
                        "Koneksi database tidak tersedia."
                );
                return;
            }

            try (PreparedStatement ps =
                    koneksi.prepareStatement(sql)) {

                ps.setString(1, "PT TLL");
                ps.setString(2, "Desa Nunkurus");

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        DataTambak data = new DataTambak(
                                rs.getInt("id"),
                                rs.getString("nama_tambak"),
                                rs.getString("lokasi"),
                                rs.getDouble("luas_hektar"),
                                rs.getString("pemilik")
                        );

                        daftarTambak.add(data);
                    }
                }
            }

            if (daftarTambak.isEmpty()) {
                tampilkanPesan(
                        "Data Tidak Ditemukan",
                        "Data PT TLL di Desa Nunkurus tidak ditemukan "
                        + "di tabel tbltambak. Periksa kembali database."
                );
            }

        } catch (SQLException e) {

            tampilkanPesan(
                    "Kesalahan Database",
                    e.getMessage()
            );
        }
    }

    // MENAMPILKAN PESAN
    private static void tampilkanPesan(
            String judul,
            String isi) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(isi);

        alert.showAndWait();
    }
}
