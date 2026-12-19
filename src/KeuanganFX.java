
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

public class KeuanganFX {

    private static final String NAVY = "#142D46";
    private static final String TEAL = "#009688";
    private static final String BLUE = "#2D73BE";
    private static final String RED = "#D24141";
    private static final String BG = "#F4F7FB";

    private static TextField idField;
    private static DatePicker tanggalPicker;
    private static ComboBox<String> jenisCombo;
    private static TextField keteranganField;
    private static TextField jumlahField;

    private static TableView<DataKeuangan> tabel;
    private static ObservableList<DataKeuangan> daftarData;

    public static void tampilkanContoh() {

        Stage stage = new Stage();

        // JUDUL HALAMAN
        Label judul = new Label("Data Keuangan");
        judul.setStyle(
            "-fx-font-size: 23px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #142D46;"
        );

        Label subjudul = new Label(
            "Pencatatan pemasukan dan pengeluaran tambak garam"
        );
        subjudul.setStyle("-fx-text-fill: #718096; -fx-font-size: 13px;");

        VBox header = new VBox(7, judul, subjudul);

        // FORM INPUT
        idField = new TextField();
        idField.setPromptText("ID otomatis");
        idField.setEditable(false);

        tanggalPicker = new DatePicker(LocalDate.now());
        tanggalPicker.setMaxWidth(Double.MAX_VALUE);

        jenisCombo = new ComboBox<>();
        jenisCombo.getItems().addAll("Pemasukan", "Pengeluaran");
        jenisCombo.setPromptText("Pilih jenis");
        jenisCombo.setMaxWidth(Double.MAX_VALUE);

        keteranganField = new TextField();
        keteranganField.setPromptText("Masukkan keterangan");

        jumlahField = new TextField();
        jumlahField.setPromptText("Masukkan jumlah");

        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(12);
        form.setPadding(new Insets(20));

        form.add(label("ID"), 0, 0);
        form.add(idField, 0, 1);

        form.add(label("Tanggal"), 1, 0);
        form.add(tanggalPicker, 1, 1);

        form.add(label("Jenis Transaksi"), 2, 0);
        form.add(jenisCombo, 2, 1);

        form.add(label("Keterangan"), 0, 2);
        form.add(keteranganField, 0, 3, 2, 1);

        form.add(label("Jumlah (Rp)"), 2, 2);
        form.add(jumlahField, 2, 3);

        ColumnConstraints kolom1 = new ColumnConstraints();
        ColumnConstraints kolom2 = new ColumnConstraints();
        ColumnConstraints kolom3 = new ColumnConstraints();

        kolom1.setPercentWidth(33.33);
        kolom2.setPercentWidth(33.33);
        kolom3.setPercentWidth(33.34);

        form.getColumnConstraints().addAll(
            kolom1, kolom2, kolom3
        );

        // TOMBOL
        Button simpanButton = new Button("Simpan");
        Button ubahButton = new Button("Ubah");
        Button hapusButton = new Button("Hapus");

        aturTombol(simpanButton, TEAL);
        aturTombol(ubahButton, BLUE);
        aturTombol(hapusButton, RED);

        simpanButton.setOnAction(e -> simpanData());
        ubahButton.setOnAction(e -> ubahData());
        hapusButton.setOnAction(e -> hapusData());

        HBox tombol = new HBox(
            10, simpanButton, ubahButton, hapusButton
        );
        tombol.setAlignment(Pos.CENTER_LEFT);
        tombol.setPadding(new Insets(0, 20, 15, 20));

        // TABEL DATA KEUANGAN
        tabel = new TableView<>();
        daftarData = FXCollections.observableArrayList();
        tabel.setItems(daftarData);

        TableColumn<DataKeuangan, String> kolomId =
            new TableColumn<>("ID");
        kolomId.setCellValueFactory(
            d -> d.getValue().idProperty()
        );

        TableColumn<DataKeuangan, String> kolomTanggal =
            new TableColumn<>("Tanggal");
        kolomTanggal.setCellValueFactory(
            d -> d.getValue().tanggalProperty()
        );

        TableColumn<DataKeuangan, String> kolomJenis =
            new TableColumn<>("Jenis Transaksi");
        kolomJenis.setCellValueFactory(
            d -> d.getValue().jenisProperty()
        );

        TableColumn<DataKeuangan, String> kolomKeterangan =
            new TableColumn<>("Keterangan");
        kolomKeterangan.setCellValueFactory(
            d -> d.getValue().keteranganProperty()
        );

        TableColumn<DataKeuangan, String> kolomJumlah =
            new TableColumn<>("Jumlah (Rp)");
        kolomJumlah.setCellValueFactory(
            d -> d.getValue().jumlahProperty()
        );

        kolomId.setPrefWidth(60);
        kolomTanggal.setPrefWidth(130);
        kolomJenis.setPrefWidth(150);
        kolomKeterangan.setPrefWidth(280);
        kolomJumlah.setPrefWidth(170);

        tabel.getColumns().addAll(
            kolomId,
            kolomTanggal,
            kolomJenis,
            kolomKeterangan,
            kolomJumlah
        );

        tabel.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY
        );

        tabel.setPlaceholder(
            new Label("Belum ada data keuangan")
        );

        // MEMILIH DATA DARI TABEL
        tabel.getSelectionModel().selectedItemProperty()
            .addListener((obs, lama, baru) -> {
                if (baru != null) {
                    idField.setText(baru.getId());
                    tanggalPicker.setValue(
                        LocalDate.parse(baru.getTanggal())
                    );
                    jenisCombo.setValue(baru.getJenis());
                    keteranganField.setText(
                        baru.getKeterangan()
                    );
                    jumlahField.setText(baru.getJumlah());
                }
            });

        // KARTU FORM
        VBox formCard = new VBox(5, form, tombol);
        formCard.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #E3EAF2;" +
            "-fx-border-radius: 12;"
        );

        // KARTU TABEL
        VBox tabelCard = new VBox(10, tabel);
        tabelCard.setPadding(new Insets(15));
        tabelCard.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #E3EAF2;" +
            "-fx-border-radius: 12;"
        );
        VBox.setVgrow(tabel, Priority.ALWAYS);

        // TAMPILAN UTAMA
        VBox utama = new VBox(
            18, header, formCard, tabelCard
        );
        utama.setPadding(new Insets(25));
        utama.setStyle("-fx-background-color: " + BG + ";");
        VBox.setVgrow(tabelCard, Priority.ALWAYS);

        // UKURAN JENDELA TETAP 1000 x 600
        Scene scene = new Scene(utama, 1000, 600);

        stage.setTitle("SITAGAR - Data Keuangan");
        stage.setScene(scene);
        stage.show();

        tampilkanData();
    }

    // LABEL FORM
    private static Label label(String teks) {
        Label l = new Label(teks);
        l.setStyle(
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #34495E;" +
            "-fx-font-size: 12px;"
        );
        return l;
    }

    // PENGATURAN TOMBOL
    private static void aturTombol(Button tombol, String warna) {
        tombol.setStyle(
            "-fx-background-color: " + warna + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 7;" +
            "-fx-padding: 10 22 10 22;" +
            "-fx-cursor: hand;"
        );
    }

    // VALIDASI DATA
    private static boolean validasi() {

        if (tanggalPicker.getValue() == null) {
            pesan("Pilih tanggal transaksi!");
            return false;
        }

        if (jenisCombo.getValue() == null) {
            pesan("Pilih jenis transaksi!");
            return false;
        }

        if (keteranganField.getText().trim().isEmpty()) {
            pesan("Keterangan tidak boleh kosong!");
            return false;
        }

        if (jumlahField.getText().trim().isEmpty()) {
            pesan("Jumlah tidak boleh kosong!");
            return false;
        }

        try {
            BigDecimal jumlah = new BigDecimal(
                jumlahField.getText().trim()
            );

            if (jumlah.compareTo(BigDecimal.ZERO) <= 0) {
                pesan("Jumlah harus lebih besar dari nol!");
                return false;
            }

        } catch (NumberFormatException ex) {
            pesan("Jumlah harus berupa angka yang valid!");
            return false;
        }

        return true;
    }

    // SIMPAN DATA
    private static void simpanData() {

        if (!validasi()) return;

        String sql =
            "INSERT INTO tblkeuangan " +
            "(tanggal, jenis, keterangan, jumlah) " +
            "VALUES (?, ?, ?, ?)";

        try {
            Connection conn = Koneksi.getKoneksi();

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setDate(
                    1, Date.valueOf(tanggalPicker.getValue())
                );
                ps.setString(2, jenisCombo.getValue());
                ps.setString(
                    3, keteranganField.getText().trim()
                );
                ps.setBigDecimal(
                    4, new BigDecimal(jumlahField.getText().trim())
                );

                ps.executeUpdate();
            }

            pesan("Data keuangan berhasil disimpan!");
            tampilkanData();
            bersihkanForm();

        } catch (Exception ex) {
            pesan("Gagal menyimpan data: " + ex.getMessage());
        }
    }

    // UBAH DATA
    private static void ubahData() {

        if (idField.getText().isEmpty()) {
            pesan("Pilih data yang ingin diubah dari tabel!");
            return;
        }

        if (!validasi()) return;

        String sql =
            "UPDATE tblkeuangan SET tanggal=?, jenis=?, " +
            "keterangan=?, jumlah=? WHERE id=?";

        try {
            Connection conn = Koneksi.getKoneksi();

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setDate(
                    1, Date.valueOf(tanggalPicker.getValue())
                );
                ps.setString(2, jenisCombo.getValue());
                ps.setString(
                    3, keteranganField.getText().trim()
                );
                ps.setBigDecimal(
                    4, new BigDecimal(jumlahField.getText().trim())
                );
                ps.setInt(5, Integer.parseInt(idField.getText()));

                ps.executeUpdate();
            }

            pesan("Data keuangan berhasil diubah!");
            tampilkanData();
            bersihkanForm();

        } catch (Exception ex) {
            pesan("Gagal mengubah data: " + ex.getMessage());
        }
    }

    // HAPUS DATA
    private static void hapusData() {

        if (idField.getText().isEmpty()) {
            pesan("Pilih data yang ingin dihapus dari tabel!");
            return;
        }

        Alert konfirmasi = new Alert(
            Alert.AlertType.CONFIRMATION
        );
        konfirmasi.setTitle("Konfirmasi Hapus");
        konfirmasi.setHeaderText("Hapus Data Keuangan");
        konfirmasi.setContentText(
            "Apakah Anda yakin ingin menghapus data ini?"
        );

        if (konfirmasi.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {
            return;
        }

        String sql = "DELETE FROM tblkeuangan WHERE id=?";

        try {
            Connection conn = Koneksi.getKoneksi();

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(
                    1, Integer.parseInt(idField.getText())
                );
                ps.executeUpdate();
            }

            pesan("Data keuangan berhasil dihapus!");
            tampilkanData();
            bersihkanForm();

        } catch (Exception ex) {
            pesan("Gagal menghapus data: " + ex.getMessage());
        }
    }

    // MENAMPILKAN DATA DARI DATABASE
    private static void tampilkanData() {

        daftarData.clear();

        String sql =
            "SELECT id, tanggal, jenis, keterangan, jumlah " +
            "FROM tblkeuangan ORDER BY id DESC";

        try {
            Connection conn = Koneksi.getKoneksi();

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    daftarData.add(new DataKeuangan(
                        String.valueOf(rs.getInt("id")),
                        rs.getDate("tanggal").toString(),
                        rs.getString("jenis"),
                        rs.getString("keterangan"),
                        rs.getBigDecimal("jumlah").toPlainString()
                    ));
                }
            }

        } catch (Exception ex) {
            pesan("Gagal mengambil data: " + ex.getMessage());
        }
    }

    // MEMBERSIHKAN FORM
    private static void bersihkanForm() {
        idField.clear();
        tanggalPicker.setValue(LocalDate.now());
        jenisCombo.setValue(null);
        keteranganField.clear();
        jumlahField.clear();
        tabel.getSelectionModel().clearSelection();
    }

    // PESAN INFORMASI
    private static void pesan(String isi) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Informasi SITAGAR");
        alert.setHeaderText(null);
        alert.setContentText(isi);
        alert.showAndWait();
    }

    // CLASS DATA KEUANGAN
    public static class DataKeuangan {

        private final javafx.beans.property.SimpleStringProperty id;
        private final javafx.beans.property.SimpleStringProperty tanggal;
        private final javafx.beans.property.SimpleStringProperty jenis;
        private final javafx.beans.property.SimpleStringProperty keterangan;
        private final javafx.beans.property.SimpleStringProperty jumlah;

        public DataKeuangan(
            String id,
            String tanggal,
            String jenis,
            String keterangan,
            String jumlah
        ) {
            this.id = new javafx.beans.property.SimpleStringProperty(id);
            this.tanggal = new javafx.beans.property.SimpleStringProperty(tanggal);
            this.jenis = new javafx.beans.property.SimpleStringProperty(jenis);
            this.keterangan = new javafx.beans.property.SimpleStringProperty(keterangan);
            this.jumlah = new javafx.beans.property.SimpleStringProperty(jumlah);
        }

        public javafx.beans.property.StringProperty idProperty() {
            return id;
        }

        public javafx.beans.property.StringProperty tanggalProperty() {
            return tanggal;
        }

        public javafx.beans.property.StringProperty jenisProperty() {
            return jenis;
        }

        public javafx.beans.property.StringProperty keteranganProperty() {
            return keterangan;
        }

        public javafx.beans.property.StringProperty jumlahProperty() {
            return jumlah;
        }

        public String getId() {
            return id.get();
        }

        public String getTanggal() {
            return tanggal.get();
        }

        public String getJenis() {
            return jenis.get();
        }

        public String getKeterangan() {
            return keterangan.get();
        }

        public String getJumlah() {
            return jumlah.get();
        }
    }
}
