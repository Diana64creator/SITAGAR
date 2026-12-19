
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

public class PenjualanFX {

    private static TableView<DataPenjualan> tabel;
    private static ObservableList<DataPenjualan> daftarData;

    private static TextField idField;
    private static DatePicker tanggalField;
    private static TextField pembeliField;
    private static TextField jenisGaramField;
    private static TextField jumlahField;
    private static TextField hargaField;
    private static TextField keteranganField;

    private static int idDipilih = -1;

    public static void tampilkanContoh() {

        Stage stage = new Stage();
        stage.setTitle("SITAGAR - Data Penjualan");

        daftarData = FXCollections.observableArrayList();
        tabel = new TableView<>();

        Label judul = new Label("Data Penjualan Garam");
        judul.setStyle(
            "-fx-font-size: 23px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #142D46;"
        );

        Label subjudul = new Label(
            "Kelola pencatatan penjualan hasil tambak garam"
        );

        subjudul.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill: #64748b;"
        );

        VBox header = new VBox(5, judul, subjudul);

        idField = new TextField();
        idField.setPromptText("ID otomatis");
        idField.setEditable(false);
        idField.setStyle("-fx-background-color: #e9eef5;");

        tanggalField = new DatePicker();
        tanggalField.setPromptText("Pilih tanggal");

        pembeliField = new TextField();
        pembeliField.setPromptText("Masukkan nama pembeli");

        jenisGaramField = new TextField();
        jenisGaramField.setPromptText("Masukkan jenis garam");

        jumlahField = new TextField();
        jumlahField.setPromptText("Jumlah penjualan");

        hargaField = new TextField();
        hargaField.setPromptText("Harga penjualan");

        keteranganField = new TextField();
        keteranganField.setPromptText("Masukkan keterangan");

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(12);
        form.setPadding(new Insets(15));

        tambahBaris(form, "ID", idField, 0);
        tambahBaris(form, "Tanggal", tanggalField, 1);
        tambahBaris(form, "Pembeli", pembeliField, 2);
        tambahBaris(form, "Jenis Garam", jenisGaramField, 3);
        tambahBaris(form, "Jumlah", jumlahField, 4);
        tambahBaris(form, "Harga (Rp)", hargaField, 5);
        tambahBaris(form, "Keterangan", keteranganField, 6);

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
            new Label("Form Pencatatan Penjualan"),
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

        TableColumn<DataPenjualan, Integer> kolomId =
            new TableColumn<>("ID");

        kolomId.setCellValueFactory(
            new PropertyValueFactory<>("id")
        );

        TableColumn<DataPenjualan, String> kolomTanggal =
            new TableColumn<>("Tanggal");

        kolomTanggal.setCellValueFactory(
            new PropertyValueFactory<>("tanggal")
        );

        TableColumn<DataPenjualan, String> kolomPembeli =
            new TableColumn<>("Pembeli");

        kolomPembeli.setCellValueFactory(
            new PropertyValueFactory<>("pembeli")
        );

        TableColumn<DataPenjualan, String> kolomJenis =
            new TableColumn<>("Jenis Garam");

        kolomJenis.setCellValueFactory(
            new PropertyValueFactory<>("jenisGaram")
        );

        TableColumn<DataPenjualan, Double> kolomJumlah =
            new TableColumn<>("Jumlah");

        kolomJumlah.setCellValueFactory(
            new PropertyValueFactory<>("jumlah")
        );

        TableColumn<DataPenjualan, Double> kolomHarga =
            new TableColumn<>("Harga (Rp)");

        kolomHarga.setCellValueFactory(
            new PropertyValueFactory<>("harga")
        );

        TableColumn<DataPenjualan, String> kolomKeterangan =
            new TableColumn<>("Keterangan");

        kolomKeterangan.setCellValueFactory(
            new PropertyValueFactory<>("keterangan")
        );

        tabel.getColumns().addAll(
            kolomId,
            kolomTanggal,
            kolomPembeli,
            kolomJenis,
            kolomJumlah,
            kolomHarga,
            kolomKeterangan
        );

        tabel.setItems(daftarData);
        tabel.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY
        );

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

                    pembeliField.setText(baru.getPembeli());
                    jenisGaramField.setText(baru.getJenisGaram());

                    jumlahField.setText(
                        String.valueOf(baru.getJumlah())
                    );

                    hargaField.setText(
                        String.valueOf(baru.getHarga())
                    );

                    keteranganField.setText(baru.getKeterangan());
                }
            });

        simpanButton.setOnAction(e -> simpanData());
        ubahButton.setOnAction(e -> ubahData());
        hapusButton.setOnAction(e -> hapusData());

        VBox root = new VBox(
            18,
            header,
            formBox,
            new Label("Daftar Data Penjualan"),
            tabel
        );

        root.setPadding(new Insets(22));
        root.setStyle("-fx-background-color: #F4F7FB;");

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: #F4F7FB;");

        Scene scene = new Scene(scroll, 1000, 600);

        stage.setScene(scene);
        stage.show();

        muatData();
    }

    // Membuat baris form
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

    // Mengubah format angka Indonesia menjadi angka Java
    private static double bacaAngka(String teks) {

        String angka = teks.trim()
                .replace("Rp", "")
                .replace("rp", "")
                .replace(" ", "");

        if (angka.isEmpty()) {
            throw new NumberFormatException();
        }

        // Jika terdapat titik dan koma:
        // 1.000,50 menjadi 1000.50
        if (angka.contains(".") && angka.contains(",")) {
            angka = angka.replace(".", "")
                         .replace(",", ".");
        }

        // Jika hanya koma:
        // 1000,50 menjadi 1000.50
        else if (angka.contains(",")) {
            angka = angka.replace(",", ".");
        }

        // Jika hanya titik:
        // 1.000 dianggap 1000
        // 1000.50 tetap 1000.50
        else if (angka.contains(".")) {

            int posisiTitik = angka.indexOf(".");
            int jumlahDesimal = angka.length() - posisiTitik - 1;

            if (jumlahDesimal == 3) {
                angka = angka.replace(".", "");
            }
        }

        double hasil = Double.parseDouble(angka);

        if (!Double.isFinite(hasil)) {
            throw new NumberFormatException();
        }

        return hasil;
    }

    // Validasi data
    private static boolean validasi() {

        if (tanggalField.getValue() == null ||
            pembeliField.getText().trim().isEmpty() ||
            jenisGaramField.getText().trim().isEmpty() ||
            jumlahField.getText().trim().isEmpty() ||
            hargaField.getText().trim().isEmpty() ||
            keteranganField.getText().trim().isEmpty()) {

            tampilkanPesan(
                "Peringatan",
                "Semua kolom harus diisi."
            );

            return false;
        }

        try {

            double jumlah = bacaAngka(jumlahField.getText());
            double harga = bacaAngka(hargaField.getText());

            if (jumlah <= 0 || harga <= 0) {

                tampilkanPesan(
                    "Peringatan",
                    "Jumlah dan harga harus lebih dari nol."
                );

                return false;
            }

        } catch (NumberFormatException e) {

            tampilkanPesan(
                "Peringatan",
                "Jumlah dan harga harus berupa angka yang valid."
            );

            return false;
        }

        return true;
    }

    // Menyimpan data
    private static void simpanData() {

        if (!validasi()) return;

        String sql =
            "INSERT INTO tblpenjualan " +
            "(tanggal, pembeli, jenis_garam, jumlah, harga, keterangan) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            Connection conn = Koneksi.getKoneksi();

            try (PreparedStatement ps =
                conn.prepareStatement(sql)) {

                ps.setDate(
                    1,
                    Date.valueOf(tanggalField.getValue())
                );

                ps.setString(2, pembeliField.getText().trim());
                ps.setString(3, jenisGaramField.getText().trim());

                ps.setDouble(
                    4,
                    bacaAngka(jumlahField.getText())
                );

                ps.setDouble(
                    5,
                    bacaAngka(hargaField.getText())
                );

                ps.setString(6, keteranganField.getText().trim());

                ps.executeUpdate();
            }

            tampilkanPesan(
                "Berhasil",
                "Data penjualan berhasil disimpan."
            );

            muatData();
            bersihkanForm();

        } catch (Exception e) {

            tampilkanPesan(
                "Kesalahan",
                "Gagal menyimpan data: " + e.getMessage()
            );
        }
    }

    // Mengubah data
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
            "UPDATE tblpenjualan SET " +
            "tanggal=?, pembeli=?, jenis_garam=?, jumlah=?, " +
            "harga=?, keterangan=? WHERE id=?";

        try {

            Connection conn = Koneksi.getKoneksi();

            try (PreparedStatement ps =
                conn.prepareStatement(sql)) {

                ps.setDate(
                    1,
                    Date.valueOf(tanggalField.getValue())
                );

                ps.setString(2, pembeliField.getText().trim());
                ps.setString(3, jenisGaramField.getText().trim());

                ps.setDouble(
                    4,
                    bacaAngka(jumlahField.getText())
                );

                ps.setDouble(
                    5,
                    bacaAngka(hargaField.getText())
                );

                ps.setString(6, keteranganField.getText().trim());
                ps.setInt(7, idDipilih);

                ps.executeUpdate();
            }

            tampilkanPesan(
                "Berhasil",
                "Data penjualan berhasil diubah."
            );

            muatData();
            bersihkanForm();

        } catch (Exception e) {

            tampilkanPesan(
                "Kesalahan",
                "Gagal mengubah data: " + e.getMessage()
            );
        }
    }

    // Menghapus data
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
        konfirmasi.setHeaderText("Hapus Data Penjualan");

        konfirmasi.setContentText(
            "Apakah Anda yakin ingin menghapus data ini?"
        );

        if (konfirmasi.showAndWait().orElse(
            ButtonType.CANCEL
        ) != ButtonType.OK) {

            return;
        }

        String sql = "DELETE FROM tblpenjualan WHERE id=?";

        try {

            Connection conn = Koneksi.getKoneksi();

            try (PreparedStatement ps =
                conn.prepareStatement(sql)) {

                ps.setInt(1, idDipilih);
                ps.executeUpdate();
            }

            tampilkanPesan(
                "Berhasil",
                "Data penjualan berhasil dihapus."
            );

            muatData();
            bersihkanForm();

        } catch (Exception e) {

            tampilkanPesan(
                "Kesalahan",
                "Gagal menghapus data: " + e.getMessage()
            );
        }
    }

    // Mengambil data dari database
    private static void muatData() {

        daftarData.clear();

        String sql =
            "SELECT id, tanggal, pembeli, jenis_garam, " +
            "jumlah, harga, keterangan " +
            "FROM tblpenjualan ORDER BY id DESC";

        try {

            Connection conn = Koneksi.getKoneksi();

            try (PreparedStatement ps =
                    conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    daftarData.add(
                        new DataPenjualan(
                            rs.getInt("id"),
                            rs.getDate("tanggal").toString(),
                            rs.getString("pembeli"),
                            rs.getString("jenis_garam"),
                            rs.getDouble("jumlah"),
                            rs.getDouble("harga"),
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

    // Mengosongkan form
    private static void bersihkanForm() {

        idField.clear();
        tanggalField.setValue(null);
        pembeliField.clear();
        jenisGaramField.clear();
        jumlahField.clear();
        hargaField.clear();
        keteranganField.clear();

        idDipilih = -1;

        tabel.getSelectionModel().clearSelection();
    }

    // Menampilkan pesan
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

    // Class DataPenjualan
    public static class DataPenjualan {

        private int id;
        private String tanggal;
        private String pembeli;
        private String jenisGaram;
        private double jumlah;
        private double harga;
        private String keterangan;

        public DataPenjualan(
            int id,
            String tanggal,
            String pembeli,
            String jenisGaram,
            double jumlah,
            double harga,
            String keterangan
        ) {

            this.id = id;
            this.tanggal = tanggal;
            this.pembeli = pembeli;
            this.jenisGaram = jenisGaram;
            this.jumlah = jumlah;
            this.harga = harga;
            this.keterangan = keterangan;
        }

        public int getId() {
            return id;
        }

        public String getTanggal() {
            return tanggal;
        }

        public String getPembeli() {
            return pembeli;
        }

        public String getJenisGaram() {
            return jenisGaram;
        }

        public double getJumlah() {
            return jumlah;
        }

        public double getHarga() {
            return harga;
        }

        public String getKeterangan() {
            return keterangan;
        }
    }
}
