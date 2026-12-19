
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
import java.sql.Date;

public class ProduksiFX {

    private static TableView<DataProduksi> tabel;
    private static ObservableList<DataProduksi> daftarData;

    private static TextField idField;
    private static DatePicker tanggalField;
    private static TextField tambakField;
    private static TextField jumlahField;
    private static TextField keteranganField;

    private static int idDipilih = -1;

    public static void tampilkanContoh() {

        Stage stage = new Stage();
        stage.setTitle("SITAGAR - Data Produksi");

        daftarData = FXCollections.observableArrayList();
        tabel = new TableView<>();

        Label judul = new Label("Data Produksi Garam");
        judul.setStyle(
            "-fx-font-size: 23px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #142D46;"
        );

        Label subjudul = new Label(
            "Kelola pencatatan hasil produksi tambak garam"
        );

        subjudul.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill: #64748b;"
        );

        VBox header = new VBox(5, judul, subjudul);

        // ID otomatis dari database
        idField = new TextField();
        idField.setPromptText("ID otomatis");
        idField.setEditable(false);
        idField.setStyle("-fx-background-color: #f1f5f9;");

        tanggalField = new DatePicker();
        tanggalField.setPromptText("Pilih tanggal");

        // Nama tambak diisi secara manual
        tambakField = new TextField();
        tambakField.setPromptText("Masukkan nama tambak");

        jumlahField = new TextField();
        jumlahField.setPromptText("Masukkan jumlah produksi dalam ton");

        keteranganField = new TextField();
        keteranganField.setPromptText("Keterangan produksi");

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(12);
        form.setPadding(new Insets(15));

        form.add(new Label("ID"), 0, 0);
        form.add(idField, 1, 0);

        form.add(new Label("Tanggal"), 0, 1);
        form.add(tanggalField, 1, 1);

        form.add(new Label("Nama Tambak"), 0, 2);
        form.add(tambakField, 1, 2);

        form.add(new Label("Jumlah (Ton)"), 0, 3);
        form.add(jumlahField, 1, 3);

        form.add(new Label("Keterangan"), 0, 4);
        form.add(keteranganField, 1, 4);

        idField.setMaxWidth(Double.MAX_VALUE);
        tanggalField.setMaxWidth(Double.MAX_VALUE);
        tambakField.setMaxWidth(Double.MAX_VALUE);
        jumlahField.setMaxWidth(Double.MAX_VALUE);
        keteranganField.setMaxWidth(Double.MAX_VALUE);

        ColumnConstraints kolom1 = new ColumnConstraints();
        kolom1.setMinWidth(110);

        ColumnConstraints kolom2 = new ColumnConstraints();
        kolom2.setHgrow(Priority.ALWAYS);

        form.getColumnConstraints().addAll(kolom1, kolom2);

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
            new Label("Form Pencatatan Produksi"),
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

        // Kolom tabel ID
        TableColumn<DataProduksi, Integer> kolomId =
            new TableColumn<>("ID");

        kolomId.setCellValueFactory(
            new PropertyValueFactory<>("id")
        );

        TableColumn<DataProduksi, String> kolomTanggal =
            new TableColumn<>("Tanggal");

        kolomTanggal.setCellValueFactory(
            new PropertyValueFactory<>("tanggal")
        );

        TableColumn<DataProduksi, String> kolomTambak =
            new TableColumn<>("Nama Tambak");

        kolomTambak.setCellValueFactory(
            new PropertyValueFactory<>("namaTambak")
        );

        TableColumn<DataProduksi, Double> kolomJumlah =
            new TableColumn<>("Jumlah (Ton)");

        kolomJumlah.setCellValueFactory(
            new PropertyValueFactory<>("jumlah")
        );

        TableColumn<DataProduksi, String> kolomKeterangan =
            new TableColumn<>("Keterangan");

        kolomKeterangan.setCellValueFactory(
            new PropertyValueFactory<>("keterangan")
        );

        tabel.getColumns().addAll(
            kolomId,
            kolomTanggal,
            kolomTambak,
            kolomJumlah,
            kolomKeterangan
        );

        tabel.setItems(daftarData);
        tabel.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY
        );

        // Ketika data pada tabel dipilih
        tabel.getSelectionModel()
            .selectedItemProperty()
            .addListener((observable, lama, baru) -> {

                if (baru != null) {

                    idDipilih = baru.getId();

                    idField.setText(
                        String.valueOf(baru.getId())
                    );

                    tanggalField.setValue(
                        Date.valueOf(baru.getTanggal()).toLocalDate()
                    );

                    tambakField.setText(
                        baru.getNamaTambak()
                    );

                    jumlahField.setText(
                        String.valueOf(baru.getJumlah())
                    );

                    keteranganField.setText(
                        baru.getKeterangan()
                    );
                }
            });

        simpanButton.setOnAction(e -> simpanData());
        ubahButton.setOnAction(e -> ubahData());
        hapusButton.setOnAction(e -> hapusData());

        VBox root = new VBox(
            18,
            header,
            formBox,
            new Label("Daftar Data Produksi"),
            tabel
        );

        root.setPadding(new Insets(22));
        root.setStyle("-fx-background-color: #F4F7FB;");

        Scene scene = new Scene(root, 1000, 600);

        stage.setScene(scene);

        // Perbarui dashboard ketika jendela Produksi ditutup
        stage.setOnHidden(e ->
            DashboardFX.muatDataDashboard()
        );

        stage.show();

        muatData();
    }

    // =====================================
    // VALIDASI FORM
    // =====================================

    private static boolean validasi() {

        if (tanggalField.getValue() == null ||
            tambakField.getText().trim().isEmpty() ||
            jumlahField.getText().trim().isEmpty() ||
            keteranganField.getText().trim().isEmpty()) {

            tampilkanPesan(
                "Peringatan",
                "Semua kolom harus diisi."
            );

            return false;
        }

        try {

            double jumlah = bacaJumlah();

            if (!Double.isFinite(jumlah) || jumlah <= 0) {

                tampilkanPesan(
                    "Peringatan",
                    "Jumlah produksi harus lebih dari nol."
                );

                return false;
            }

        } catch (NumberFormatException e) {

            tampilkanPesan(
                "Peringatan",
                "Jumlah produksi harus berupa angka. Contoh: 5 atau 5.5"
            );

            return false;
        }

        return true;
    }

    // =====================================
    // MEMBACA JUMLAH PRODUKSI
    // =====================================

    private static double bacaJumlah() {

        return Double.parseDouble(
            jumlahField.getText().trim().replace(",", ".")
        );
    }

    // =====================================
    // SIMPAN DATA PRODUKSI
    // =====================================

    private static void simpanData() {

        if (!validasi()) return;

        String sql =
            "INSERT INTO tblproduksi " +
            "(tanggal, nama_tambak, jumlah, keterangan) " +
            "VALUES (?, ?, ?, ?)";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) {
                throw new Exception("Koneksi database tidak tersedia.");
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setDate(
                    1,
                    Date.valueOf(tanggalField.getValue())
                );

                ps.setString(
                    2,
                    tambakField.getText().trim()
                );

                ps.setDouble(3, bacaJumlah());

                ps.setString(
                    4,
                    keteranganField.getText().trim()
                );

                ps.executeUpdate();
            }

            muatData();
            bersihkanForm();

            // Perbarui dashboard setelah penyimpanan berhasil
            DashboardFX.muatDataDashboard();

            tampilkanPesan(
                "Berhasil",
                "Data produksi berhasil disimpan."
            );

        } catch (Exception e) {

            tampilkanPesan(
                "Kesalahan",
                "Gagal menyimpan data: " + e.getMessage()
            );
        }
    }

    // =====================================
    // UBAH DATA PRODUKSI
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
            "UPDATE tblproduksi SET " +
            "tanggal=?, nama_tambak=?, jumlah=?, keterangan=? " +
            "WHERE id=?";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) {
                throw new Exception("Koneksi database tidak tersedia.");
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setDate(
                    1,
                    Date.valueOf(tanggalField.getValue())
                );

                ps.setString(
                    2,
                    tambakField.getText().trim()
                );

                ps.setDouble(3, bacaJumlah());

                ps.setString(
                    4,
                    keteranganField.getText().trim()
                );

                ps.setInt(5, idDipilih);

                ps.executeUpdate();
            }

            muatData();
            bersihkanForm();

            // Perbarui dashboard setelah perubahan berhasil
            DashboardFX.muatDataDashboard();

            tampilkanPesan(
                "Berhasil",
                "Data produksi berhasil diubah."
            );

        } catch (Exception e) {

            tampilkanPesan(
                "Kesalahan",
                "Gagal mengubah data: " + e.getMessage()
            );
        }
    }

    // =====================================
    // HAPUS DATA PRODUKSI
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
        konfirmasi.setHeaderText("Hapus Data Produksi");

        konfirmasi.setContentText(
            "Apakah Anda yakin ingin menghapus data ini?"
        );

        if (konfirmasi.showAndWait().orElse(
            ButtonType.CANCEL
        ) != ButtonType.OK) {

            return;
        }

        String sql = "DELETE FROM tblproduksi WHERE id=?";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) {
                throw new Exception("Koneksi database tidak tersedia.");
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, idDipilih);
                ps.executeUpdate();
            }

            muatData();
            bersihkanForm();

            // Perbarui dashboard setelah penghapusan berhasil
            DashboardFX.muatDataDashboard();

            tampilkanPesan(
                "Berhasil",
                "Data produksi berhasil dihapus."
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
            "SELECT id, tanggal, nama_tambak, jumlah, keterangan " +
            "FROM tblproduksi ORDER BY id DESC";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) {
                throw new Exception("Koneksi database tidak tersedia.");
            }

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    daftarData.add(
                        new DataProduksi(
                            rs.getInt("id"),
                            rs.getDate("tanggal").toString(),
                            rs.getString("nama_tambak"),
                            rs.getDouble("jumlah"),
                            rs.getString("keterangan")
                        )
                    );
                }
            }

        } catch (Exception e) {

            tampilkanPesan(
                "Kesalahan Database",
                "Gagal mengambil data: " + e.getMessage()
            );
        }
    }

    // =====================================
    // MEMBERSIHKAN FORM
    // =====================================

    private static void bersihkanForm() {

        idField.clear();
        tanggalField.setValue(null);
        tambakField.clear();
        jumlahField.clear();
        keteranganField.clear();

        idDipilih = -1;
        tabel.getSelectionModel().clearSelection();
    }

    // =====================================
    // PESAN INFORMASI
    // =====================================

    private static void tampilkanPesan(
        String judul,
        String pesan
    ) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);

        alert.showAndWait();
    }

    // =====================================
    // CLASS DATAPRODUKSI
    // =====================================

    public static class DataProduksi {

        private int id;
        private String tanggal;
        private String namaTambak;
        private double jumlah;
        private String keterangan;

        public DataProduksi(
            int id,
            String tanggal,
            String namaTambak,
            double jumlah,
            String keterangan
        ) {

            this.id = id;
            this.tanggal = tanggal;
            this.namaTambak = namaTambak;
            this.jumlah = jumlah;
            this.keterangan = keterangan;
        }

        public int getId() {
            return id;
        }

        public String getTanggal() {
            return tanggal;
        }

        public String getNamaTambak() {
            return namaTambak;
        }

        public double getJumlah() {
            return jumlah;
        }

        public String getKeterangan() {
            return keterangan;
        }
    }
}
