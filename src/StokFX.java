
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StokFX {

    private static TableView<DataStok> tabel;
    private static ObservableList<DataStok> daftarData;

    private static TextField idField;
    private static TextField jenisField;
    private static TextField jumlahField;
    private static TextField lokasiField;

    private static int idDipilih = -1;

    // =====================================
    // MENAMPILKAN FORM DATA STOK
    // =====================================

    public static void tampilkanContoh() {

        Stage stage = new Stage();
        stage.setTitle("SITAGAR - Stok Garam");

        daftarData = FXCollections.observableArrayList();
        tabel = new TableView<>();

        idDipilih = -1;

        Label judul = new Label("Data Stok Garam");
        judul.setStyle(
            "-fx-font-size: 23px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #142D46;"
        );

        Label subjudul = new Label(
            "Kelola pencatatan persediaan stok garam"
        );

        subjudul.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill: #64748b;"
        );

        VBox header = new VBox(5, judul, subjudul);

        // =====================================
        // FORM INPUT
        // =====================================

        idField = new TextField();
        idField.setPromptText("ID otomatis");
        idField.setEditable(false);
        idField.setFocusTraversable(false);
        idField.setStyle(
            "-fx-background-color: #e9eef5;" +
            "-fx-text-fill: #142D46;"
        );

        jenisField = new TextField();
        jenisField.setPromptText("Masukkan jenis garam");

        jumlahField = new TextField();
        jumlahField.setPromptText("Jumlah stok (Ton)");

        lokasiField = new TextField();
        lokasiField.setPromptText("Masukkan lokasi gudang");

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(12);
        form.setPadding(new Insets(15));

        tambahBaris(form, "ID", idField, 0);
        tambahBaris(form, "Jenis Garam", jenisField, 1);
        tambahBaris(form, "Jumlah (Ton)", jumlahField, 2);
        tambahBaris(form, "Lokasi Gudang", lokasiField, 3);

        // =====================================
        // TOMBOL
        // =====================================

        Button simpanButton = new Button("Simpan");
        Button ubahButton = new Button("Ubah");
        Button hapusButton = new Button("Hapus");

        simpanButton.setStyle(
            "-fx-background-color: #009688;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;"
        );

        ubahButton.setStyle(
            "-fx-background-color: #2D73BE;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;"
        );

        hapusButton.setStyle(
            "-fx-background-color: #D24141;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;"
        );

        HBox tombol = new HBox(
            10, simpanButton, ubahButton, hapusButton
        );

        VBox formBox = new VBox(
            10,
            new Label("Form Pencatatan Stok"),
            form,
            tombol
        );

        formBox.setPadding(new Insets(15));
        formBox.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: #e2e8f0;" +
            "-fx-border-radius: 10;"
        );

        // =====================================
        // KOLOM TABEL
        // =====================================

        TableColumn<DataStok, Integer> kolomId =
            new TableColumn<>("ID");

        kolomId.setCellValueFactory(
            new PropertyValueFactory<>("id")
        );

        TableColumn<DataStok, String> kolomJenis =
            new TableColumn<>("Jenis Garam");

        kolomJenis.setCellValueFactory(
            new PropertyValueFactory<>("jenisGaram")
        );

        TableColumn<DataStok, Double> kolomJumlah =
            new TableColumn<>("Jumlah (Ton)");

        kolomJumlah.setCellValueFactory(
            new PropertyValueFactory<>("jumlah")
        );

        TableColumn<DataStok, String> kolomLokasi =
            new TableColumn<>("Lokasi Gudang");

        kolomLokasi.setCellValueFactory(
            new PropertyValueFactory<>("lokasiGudang")
        );

        tabel.getColumns().addAll(
            kolomId,
            kolomJenis,
            kolomJumlah,
            kolomLokasi
        );

        tabel.setItems(daftarData);

        tabel.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY
        );

        // =====================================
        // MEMILIH DATA DARI TABEL
        // =====================================

        tabel.getSelectionModel()
            .selectedItemProperty()
            .addListener((observable, lama, baru) -> {

                if (baru != null) {

                    idDipilih = baru.getId();

                    idField.setText(
                        String.valueOf(baru.getId())
                    );

                    jenisField.setText(
                        baru.getJenisGaram()
                    );

                    jumlahField.setText(
                        String.valueOf(baru.getJumlah())
                    );

                    lokasiField.setText(
                        baru.getLokasiGudang()
                    );
                }
            });

        // =====================================
        // AKSI TOMBOL
        // =====================================

        simpanButton.setOnAction(e -> simpanData());
        ubahButton.setOnAction(e -> ubahData());
        hapusButton.setOnAction(e -> hapusData());

        // =====================================
        // TAMPILAN UTAMA
        // =====================================

        VBox root = new VBox(
            18,
            header,
            formBox,
            new Label("Daftar Stok Garam"),
            tabel
        );

        root.setPadding(new Insets(22));
        root.setStyle("-fx-background-color: #F4F7FB;");

        Scene scene = new Scene(root, 1000, 600);

        stage.setScene(scene);

        // Perbarui Dashboard ketika jendela ditutup
        stage.setOnHidden(e -> {
            DashboardFX.muatDataDashboard();
        });

        stage.show();

        // Muat data dan ID otomatis
        muatData();
        muatIdBerikutnya();
    }

    // =====================================
    // MENAMPILKAN ID BERIKUTNYA
    // =====================================

    private static void muatIdBerikutnya() {

        String sql =
            "SELECT COALESCE(MAX(id), 0) + 1 AS id_baru " +
            "FROM tblstok";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) {
                idField.clear();
                return;
            }

            try (
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
            ) {

                if (rs.next()) {
                    idField.setText(
                        String.valueOf(rs.getInt("id_baru"))
                    );
                }
            }

        } catch (Exception e) {

            idField.clear();
            e.printStackTrace();
        }
    }

    // =====================================
    // MEMBUAT BARIS FORM
    // =====================================

    private static void tambahBaris(
        GridPane form,
        String label,
        Control input,
        int baris
    ) {

        input.setMaxWidth(Double.MAX_VALUE);

        form.add(new Label(label), 0, baris);
        form.add(input, 1, baris);

        if (form.getColumnConstraints().isEmpty()) {

            ColumnConstraints kolom1 = new ColumnConstraints();
            kolom1.setMinWidth(110);

            ColumnConstraints kolom2 = new ColumnConstraints();
            kolom2.setHgrow(Priority.ALWAYS);

            form.getColumnConstraints().addAll(
                kolom1, kolom2
            );
        }
    }

    // =====================================
    // VALIDASI INPUT
    // =====================================

    private static boolean validasi() {

        if (jenisField.getText().trim().isEmpty() ||
            jumlahField.getText().trim().isEmpty() ||
            lokasiField.getText().trim().isEmpty()) {

            tampilkanPesan(
                "Peringatan",
                "Semua kolom harus diisi."
            );

            return false;
        }

        try {

            double jumlah = Double.parseDouble(
                jumlahField.getText().trim()
            );

            if (jumlah <= 0) {

                tampilkanPesan(
                    "Peringatan",
                    "Jumlah stok harus lebih dari nol."
                );

                return false;
            }

        } catch (NumberFormatException e) {

            tampilkanPesan(
                "Peringatan",
                "Jumlah stok harus berupa angka."
            );

            return false;
        }

        return true;
    }

    // =====================================
    // MENYIMPAN DATA STOK
    // =====================================

    private static void simpanData() {

        if (!validasi()) return;

        String sql =
            "INSERT INTO tblstok " +
            "(jenis_garam, jumlah, lokasi_gudang) " +
            "VALUES (?, ?, ?)";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) {
                tampilkanPesan(
                    "Kesalahan",
                    "Koneksi database tidak tersedia."
                );
                return;
            }

            try (PreparedStatement ps =
                conn.prepareStatement(sql)) {

                ps.setString(
                    1,
                    jenisField.getText().trim()
                );

                ps.setDouble(
                    2,
                    Double.parseDouble(
                        jumlahField.getText().trim()
                    )
                );

                ps.setString(
                    3,
                    lokasiField.getText().trim()
                );

                ps.executeUpdate();
            }

            muatData();
            bersihkanForm();

            // PERBARUI DASHBOARD SETELAH MENYIMPAN
            DashboardFX.muatDataDashboard();

            tampilkanPesan(
                "Berhasil",
                "Data stok berhasil disimpan."
            );

        } catch (Exception e) {

            tampilkanPesan(
                "Kesalahan",
                "Gagal menyimpan data: " + e.getMessage()
            );
        }
    }

    // =====================================
    // MENGUBAH DATA STOK
    // =====================================

    private static void ubahData() {

        if (idDipilih == -1) {

            tampilkanPesan(
                "Peringatan",
                "Pilih data yang ingin diubah."
            );

            return;
        }

        if (!validasi()) return;

        String sql =
            "UPDATE tblstok SET " +
            "jenis_garam=?, jumlah=?, lokasi_gudang=? " +
            "WHERE id=?";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) {
                tampilkanPesan(
                    "Kesalahan",
                    "Koneksi database tidak tersedia."
                );
                return;
            }

            try (PreparedStatement ps =
                conn.prepareStatement(sql)) {

                ps.setString(
                    1,
                    jenisField.getText().trim()
                );

                ps.setDouble(
                    2,
                    Double.parseDouble(
                        jumlahField.getText().trim()
                    )
                );

                ps.setString(
                    3,
                    lokasiField.getText().trim()
                );

                ps.setInt(4, idDipilih);

                ps.executeUpdate();
            }

            muatData();
            bersihkanForm();

            // PERBARUI DASHBOARD SETELAH MENGUBAH
            DashboardFX.muatDataDashboard();

            tampilkanPesan(
                "Berhasil",
                "Data stok berhasil diubah."
            );

        } catch (Exception e) {

            tampilkanPesan(
                "Kesalahan",
                "Gagal mengubah data: " + e.getMessage()
            );
        }
    }

    // =====================================
    // MENGHAPUS DATA STOK
    // =====================================

    private static void hapusData() {

        if (idDipilih == -1) {

            tampilkanPesan(
                "Peringatan",
                "Pilih data yang ingin dihapus."
            );

            return;
        }

        Alert konfirmasi = new Alert(
            Alert.AlertType.CONFIRMATION
        );

        konfirmasi.setTitle("Konfirmasi Hapus");
        konfirmasi.setHeaderText("Hapus Data Stok");

        konfirmasi.setContentText(
            "Apakah Anda yakin ingin menghapus data ini?"
        );

        if (konfirmasi.showAndWait().orElse(
            ButtonType.CANCEL
        ) != ButtonType.OK) {

            return;
        }

        String sql = "DELETE FROM tblstok WHERE id=?";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) {
                tampilkanPesan(
                    "Kesalahan",
                    "Koneksi database tidak tersedia."
                );
                return;
            }

            try (PreparedStatement ps =
                conn.prepareStatement(sql)) {

                ps.setInt(1, idDipilih);
                ps.executeUpdate();
            }

            muatData();
            bersihkanForm();

            // PERBARUI DASHBOARD SETELAH MENGHAPUS
            DashboardFX.muatDataDashboard();

            tampilkanPesan(
                "Berhasil",
                "Data stok berhasil dihapus."
            );

        } catch (Exception e) {

            tampilkanPesan(
                "Kesalahan",
                "Gagal menghapus data: " + e.getMessage()
            );
        }
    }

    // =====================================
    // MEMUAT DATA DARI DATABASE
    // =====================================

    private static void muatData() {

        daftarData.clear();

        String sql =
            "SELECT id, jenis_garam, jumlah, lokasi_gudang " +
            "FROM tblstok ORDER BY id DESC";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) {
                tampilkanPesan(
                    "Kesalahan Database",
                    "Koneksi database tidak tersedia."
                );
                return;
            }

            try (
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
            ) {

                while (rs.next()) {

                    daftarData.add(
                        new DataStok(
                            rs.getInt("id"),
                            rs.getString("jenis_garam"),
                            rs.getDouble("jumlah"),
                            rs.getString("lokasi_gudang")
                        )
                    );
                }
            }

        } catch (Exception e) {

            tampilkanPesan(
                "Kesalahan Database",
                "Gagal mengambil data: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // =====================================
    // MEMBERSIHKAN FORM
    // =====================================

    private static void bersihkanForm() {

        jenisField.clear();
        jumlahField.clear();
        lokasiField.clear();

        idDipilih = -1;

        tabel.getSelectionModel().clearSelection();

        // Tampilkan ID berikutnya
        muatIdBerikutnya();
    }

    // =====================================
    // MENAMPILKAN PESAN
    // =====================================

    private static void tampilkanPesan(
        String judul,
        String pesan
    ) {

        Alert alert = new Alert(
            Alert.AlertType.INFORMATION
        );

        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    // =====================================
    // CLASS DATA STOK
    // =====================================

    public static class DataStok {

        private int id;
        private String jenisGaram;
        private double jumlah;
        private String lokasiGudang;

        public DataStok(
            int id,
            String jenisGaram,
            double jumlah,
            String lokasiGudang
        ) {

            this.id = id;
            this.jenisGaram = jenisGaram;
            this.jumlah = jumlah;
            this.lokasiGudang = lokasiGudang;
        }

        public int getId() {
            return id;
        }

        public String getJenisGaram() {
            return jenisGaram;
        }

        public double getJumlah() {
            return jumlah;
        }

        public String getLokasiGudang() {
            return lokasiGudang;
        }
    }
}
