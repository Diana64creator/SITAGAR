
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;

public class PanenFX {

    private static TableView<DataPanen> tabel;
    private static ObservableList<DataPanen> daftarData;

    private static TextField idField;
    private static DatePicker tanggalField;
    private static TextField tambakField;
    private static TextField jumlahField;
    private static TextField kualitasField;
    private static TextField statusField;
    private static TextField keteranganField;

    private static int idDipilih = -1;

    // =====================================
    // MENAMPILKAN FORM DATA PANEN
    // =====================================

    public static void tampilkanContoh() {

        Stage stage = new Stage();
        stage.setTitle("SITAGAR - Data Panen");

        daftarData = FXCollections.observableArrayList();
        tabel = new TableView<>();

        idDipilih = -1;

        // =====================================
        // HEADER
        // =====================================

        Label judul = new Label("Data Panen Garam");
        judul.setStyle(
            "-fx-font-size: 23px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #142D46;"
        );

        Label subjudul = new Label(
            "Kelola pencatatan hasil panen tambak garam"
        );

        subjudul.setStyle(
            "-fx-font-size: 12px;" +
            "-fx-text-fill: #64748b;"
        );

        VBox header = new VBox(3, judul, subjudul);

        // =====================================
        // FIELD FORM
        // =====================================

        idField = new TextField();
        idField.setPromptText("ID otomatis");
        idField.setEditable(false);
        idField.setFocusTraversable(false);
        idField.setStyle(
            "-fx-background-color: #eef2f7;" +
            "-fx-text-fill: #142D46;"
        );

        tanggalField = new DatePicker();
        tanggalField.setPromptText("Pilih tanggal");

        tambakField = new TextField();
        tambakField.setPromptText("Masukkan nama tambak");

        jumlahField = new TextField();
        jumlahField.setPromptText("Jumlah panen (Ton)");

        kualitasField = new TextField();
        kualitasField.setPromptText("Masukkan kualitas panen");

        statusField = new TextField();
        statusField.setPromptText("Masukkan status panen");

        keteranganField = new TextField();
        keteranganField.setPromptText("Masukkan keterangan");

        // =====================================
        // FORM DUA KOLOM
        // =====================================

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(8);
        form.setPadding(new Insets(10));

        ColumnConstraints label1 = new ColumnConstraints();
        label1.setPercentWidth(13);

        ColumnConstraints input1 = new ColumnConstraints();
        input1.setPercentWidth(37);
        input1.setHgrow(Priority.ALWAYS);

        ColumnConstraints label2 = new ColumnConstraints();
        label2.setPercentWidth(13);

        ColumnConstraints input2 = new ColumnConstraints();
        input2.setPercentWidth(37);
        input2.setHgrow(Priority.ALWAYS);

        form.getColumnConstraints().addAll(
            label1, input1, label2, input2
        );

        tambahBaris(form, "ID", idField, 0, 0);
        tambahBaris(form, "Tanggal", tanggalField, 0, 2);

        tambahBaris(form, "Nama Tambak", tambakField, 1, 0);
        tambahBaris(form, "Jumlah (Ton)", jumlahField, 1, 2);

        tambahBaris(form, "Kualitas", kualitasField, 2, 0);
        tambahBaris(form, "Status Panen", statusField, 2, 2);

        Label labelKeterangan = new Label("Keterangan");
        keteranganField.setMaxWidth(Double.MAX_VALUE);

        form.add(labelKeterangan, 0, 3);
        form.add(keteranganField, 1, 3, 3, 1);

        // =====================================
        // TOMBOL
        // =====================================

        Button simpanButton = new Button("Simpan");
        Button ubahButton = new Button("Ubah");
        Button hapusButton = new Button("Hapus");

        simpanButton.setStyle(
            "-fx-background-color: #009688;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 8 20 8 20;"
        );

        ubahButton.setStyle(
            "-fx-background-color: #2D73BE;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 8 20 8 20;"
        );

        hapusButton.setStyle(
            "-fx-background-color: #D24141;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 8 20 8 20;"
        );

        HBox tombol = new HBox(
            10, simpanButton, ubahButton, hapusButton
        );

        tombol.setAlignment(Pos.CENTER_LEFT);

        VBox formBox = new VBox(
            8,
            new Label("Form Pencatatan Panen"),
            form,
            tombol
        );

        formBox.setPadding(new Insets(12));

        formBox.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: #e2e8f0;" +
            "-fx-border-radius: 10;"
        );

        // =====================================
        // KOLOM TABEL
        // =====================================

        TableColumn<DataPanen, Integer> kolomId =
            new TableColumn<>("ID");

        kolomId.setCellValueFactory(
            new PropertyValueFactory<>("id")
        );
        kolomId.setMinWidth(45);

        TableColumn<DataPanen, String> kolomTanggal =
            new TableColumn<>("Tanggal");

        kolomTanggal.setCellValueFactory(
            new PropertyValueFactory<>("tanggal")
        );
        kolomTanggal.setMinWidth(90);

        TableColumn<DataPanen, String> kolomTambak =
            new TableColumn<>("Nama Tambak");

        kolomTambak.setCellValueFactory(
            new PropertyValueFactory<>("namaTambak")
        );
        kolomTambak.setMinWidth(110);

        TableColumn<DataPanen, Double> kolomJumlah =
            new TableColumn<>("Jumlah (Ton)");

        kolomJumlah.setCellValueFactory(
            new PropertyValueFactory<>("jumlah")
        );
        kolomJumlah.setMinWidth(85);

        TableColumn<DataPanen, String> kolomKualitas =
            new TableColumn<>("Kualitas");

        kolomKualitas.setCellValueFactory(
            new PropertyValueFactory<>("kualitas")
        );
        kolomKualitas.setMinWidth(80);

        TableColumn<DataPanen, String> kolomStatus =
            new TableColumn<>("Status Panen");

        kolomStatus.setCellValueFactory(
            new PropertyValueFactory<>("statusPanen")
        );
        kolomStatus.setMinWidth(95);

        TableColumn<DataPanen, String> kolomKeterangan =
            new TableColumn<>("Keterangan");

        kolomKeterangan.setCellValueFactory(
            new PropertyValueFactory<>("keterangan")
        );
        kolomKeterangan.setMinWidth(100);

        tabel.getColumns().addAll(
            kolomId,
            kolomTanggal,
            kolomTambak,
            kolomJumlah,
            kolomKualitas,
            kolomStatus,
            kolomKeterangan
        );

        tabel.setItems(daftarData);

        tabel.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY
        );

        tabel.setPlaceholder(
            new Label("Belum ada data panen.")
        );

        tabel.setFixedCellSize(30);
        tabel.setMinHeight(180);
        tabel.setPrefHeight(300);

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

                    tanggalField.setValue(
                        Date.valueOf(baru.getTanggal()).toLocalDate()
                    );

                    tambakField.setText(baru.getNamaTambak());

                    jumlahField.setText(
                        String.valueOf(baru.getJumlah())
                    );

                    kualitasField.setText(baru.getKualitas());
                    statusField.setText(baru.getStatusPanen());
                    keteranganField.setText(baru.getKeterangan());
                }
            });

        // =====================================
        // AKSI TOMBOL
        // =====================================

        simpanButton.setOnAction(e -> simpanData());
        ubahButton.setOnAction(e -> ubahData());
        hapusButton.setOnAction(e -> hapusData());

        // =====================================
        // AREA TABEL
        // =====================================

        Label judulTabel = new Label("Daftar Data Panen");
        judulTabel.setStyle(
            "-fx-font-size: 15px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #142D46;"
        );

        VBox tabelBox = new VBox(7, judulTabel, tabel);
        VBox.setVgrow(tabel, Priority.ALWAYS);
        VBox.setVgrow(tabelBox, Priority.ALWAYS);

        // =====================================
        // ROOT
        // =====================================

        VBox root = new VBox(
            10,
            header,
            formBox,
            tabelBox
        );

        root.setPadding(new Insets(18));
        root.setStyle("-fx-background-color: #F4F7FB;");

        VBox.setVgrow(tabelBox, Priority.ALWAYS);

        Scene scene = new Scene(root, 1000, 600);

        stage.setScene(scene);
        stage.setWidth(1000);
        stage.setHeight(600);
        stage.setResizable(true);

        stage.setOnHidden(e -> {
            DashboardFX.muatDataDashboard();
        });

        stage.show();

        muatData();
        muatIdBerikutnya();
    }

    // =====================================
    // MENAMBAHKAN BARIS FORM
    // =====================================

    private static void tambahBaris(
        GridPane form,
        String label,
        Control input,
        int baris,
        int kolom
    ) {

        Label teks = new Label(label);

        input.setMaxWidth(Double.MAX_VALUE);
        input.setPrefHeight(32);

        teks.setStyle(
            "-fx-text-fill: #334155;" +
            "-fx-font-size: 12px;"
        );

        form.add(teks, kolom, baris);
        form.add(input, kolom + 1, baris);
    }

    // =====================================
    // MENAMPILKAN ID BERIKUTNYA
    // =====================================

    private static void muatIdBerikutnya() {

        String sql =
            "SELECT COALESCE(MAX(id), 0) + 1 AS id_baru " +
            "FROM tblpanen";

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
    // VALIDASI FORM
    // =====================================

    private static boolean validasi() {

        if (tanggalField.getValue() == null ||
            tambakField.getText().trim().isEmpty() ||
            jumlahField.getText().trim().isEmpty() ||
            kualitasField.getText().trim().isEmpty() ||
            statusField.getText().trim().isEmpty() ||
            keteranganField.getText().trim().isEmpty()) {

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
                    "Jumlah panen harus lebih dari nol."
                );

                return false;
            }

        } catch (NumberFormatException e) {

            tampilkanPesan(
                "Peringatan",
                "Jumlah panen harus berupa angka."
            );

            return false;
        }

        return true;
    }

    // =====================================
    // MENYIMPAN DATA PANEN
    // =====================================

    private static void simpanData() {

        if (!validasi()) return;

        String sql =
            "INSERT INTO tblpanen " +
            "(tanggal, nama_tambak, jumlah, kualitas, " +
            "status_panen, keterangan) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) {
                tampilkanPesan(
                    "Kesalahan",
                    "Koneksi database tidak tersedia."
                );
                return;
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

                ps.setDouble(
                    3,
                    Double.parseDouble(jumlahField.getText().trim())
                );

                ps.setString(4, kualitasField.getText().trim());
                ps.setString(5, statusField.getText().trim());
                ps.setString(6, keteranganField.getText().trim());

                ps.executeUpdate();
            }

            muatData();
            bersihkanForm();

            DashboardFX.muatDataDashboard();

            tampilkanPesan(
                "Berhasil",
                "Data panen berhasil disimpan."
            );

        } catch (Exception e) {

            tampilkanPesan(
                "Kesalahan",
                "Gagal menyimpan data: " + e.getMessage()
            );
        }
    }

    // =====================================
    // MENGUBAH DATA PANEN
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
            "UPDATE tblpanen SET " +
            "tanggal=?, nama_tambak=?, jumlah=?, kualitas=?, " +
            "status_panen=?, keterangan=? WHERE id=?";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) {
                tampilkanPesan(
                    "Kesalahan",
                    "Koneksi database tidak tersedia."
                );
                return;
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

                ps.setDouble(
                    3,
                    Double.parseDouble(jumlahField.getText().trim())
                );

                ps.setString(4, kualitasField.getText().trim());
                ps.setString(5, statusField.getText().trim());
                ps.setString(6, keteranganField.getText().trim());
                ps.setInt(7, idDipilih);

                ps.executeUpdate();
            }

            muatData();
            bersihkanForm();

            DashboardFX.muatDataDashboard();

            tampilkanPesan(
                "Berhasil",
                "Data panen berhasil diubah."
            );

        } catch (Exception e) {

            tampilkanPesan(
                "Kesalahan",
                "Gagal mengubah data: " + e.getMessage()
            );
        }
    }

    // =====================================
    // MENGHAPUS DATA PANEN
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
        konfirmasi.setHeaderText("Hapus Data Panen");

        konfirmasi.setContentText(
            "Apakah Anda yakin ingin menghapus data ini?"
        );

        if (konfirmasi.showAndWait().orElse(
            ButtonType.CANCEL
        ) != ButtonType.OK) {

            return;
        }

        String sql = "DELETE FROM tblpanen WHERE id=?";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) {
                tampilkanPesan(
                    "Kesalahan",
                    "Koneksi database tidak tersedia."
                );
                return;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, idDipilih);
                ps.executeUpdate();
            }

            muatData();
            bersihkanForm();

            DashboardFX.muatDataDashboard();

            tampilkanPesan(
                "Berhasil",
                "Data panen berhasil dihapus."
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
            "SELECT id, tanggal, nama_tambak, jumlah, " +
            "kualitas, status_panen, keterangan " +
            "FROM tblpanen ORDER BY id DESC";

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
                        new DataPanen(
                            rs.getInt("id"),
                            rs.getDate("tanggal").toString(),
                            rs.getString("nama_tambak"),
                            rs.getDouble("jumlah"),
                            rs.getString("kualitas"),
                            rs.getString("status_panen"),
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

            e.printStackTrace();
        }
    }

    // =====================================
    // MEMBERSIHKAN FORM
    // =====================================

    private static void bersihkanForm() {

        tanggalField.setValue(null);
        tambakField.clear();
        jumlahField.clear();
        kualitasField.clear();
        statusField.clear();
        keteranganField.clear();

        idDipilih = -1;

        tabel.getSelectionModel().clearSelection();

        muatIdBerikutnya();
    }

    // =====================================
    // MENAMPILKAN PESAN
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
    // CLASS DATA PANEN
    // =====================================

    public static class DataPanen {

        private int id;
        private String tanggal;
        private String namaTambak;
        private double jumlah;
        private String kualitas;
        private String statusPanen;
        private String keterangan;

        public DataPanen(
            int id,
            String tanggal,
            String namaTambak,
            double jumlah,
            String kualitas,
            String statusPanen,
            String keterangan
        ) {

            this.id = id;
            this.tanggal = tanggal;
            this.namaTambak = namaTambak;
            this.jumlah = jumlah;
            this.kualitas = kualitas;
            this.statusPanen = statusPanen;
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

        public String getKualitas() {
            return kualitas;
        }

        public String getStatusPanen() {
            return statusPanen;
        }

        public String getKeterangan() {
            return keterangan;
        }
    }
}
