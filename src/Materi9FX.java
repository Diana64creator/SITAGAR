
import javafx.application.Application;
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
import java.sql.SQLException;

public class Materi9FX extends Application {

    // ==========================================
    // 1. MODEL - OOP
    // ==========================================

    public static class Produksi {

        private int id;
        private String tanggal;
        private String namaTambak;
        private double jumlah;
        private String keterangan;

        public Produksi() {
        }

        public Produksi(int id, String tanggal,
                        String namaTambak, double jumlah,
                        String keterangan) {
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

        public void setId(int id) {
            this.id = id;
        }

        public void setTanggal(String tanggal) {
            this.tanggal = tanggal;
        }

        public void setNamaTambak(String namaTambak) {
            this.namaTambak = namaTambak;
        }

        public void setJumlah(double jumlah) {
            this.jumlah = jumlah;
        }

        public void setKeterangan(String keterangan) {
            this.keterangan = keterangan;
        }
    }

    // ==========================================
    // 2. DATABASE - MYSQL CONNECTOR/J
    // ==========================================

    public static class ProduksiDAO {

        public ObservableList<Produksi> getAll() throws SQLException {

            ObservableList<Produksi> daftar =
                    FXCollections.observableArrayList();

            String sql = "SELECT * FROM tblproduksi ORDER BY id DESC";

            try (Connection conn = Koneksi.getKoneksi();
                 PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    daftar.add(new Produksi(
                            rs.getInt("id"),
                            rs.getString("tanggal"),
                            rs.getString("nama_tambak"),
                            rs.getDouble("jumlah"),
                            rs.getString("keterangan")
                    ));
                }
            }

            return daftar;
        }

        // CREATE
        public void tambah(Produksi p) throws SQLException {

            String sql = "INSERT INTO tblproduksi "
                    + "(tanggal, nama_tambak, jumlah, keterangan) "
                    + "VALUES (?, ?, ?, ?)";

            try (Connection conn = Koneksi.getKoneksi();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, p.getTanggal());
                ps.setString(2, p.getNamaTambak());
                ps.setDouble(3, p.getJumlah());
                ps.setString(4, p.getKeterangan());

                ps.executeUpdate();
            }
        }

        // UPDATE
        public void ubah(Produksi p) throws SQLException {

            String sql = "UPDATE tblproduksi SET "
                    + "tanggal=?, nama_tambak=?, jumlah=?, "
                    + "keterangan=? WHERE id=?";

            try (Connection conn = Koneksi.getKoneksi();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, p.getTanggal());
                ps.setString(2, p.getNamaTambak());
                ps.setDouble(3, p.getJumlah());
                ps.setString(4, p.getKeterangan());
                ps.setInt(5, p.getId());

                ps.executeUpdate();
            }
        }

        // DELETE
        public void hapus(int id) throws SQLException {

            String sql = "DELETE FROM tblproduksi WHERE id=?";

            try (Connection conn = Koneksi.getKoneksi();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);
                ps.executeUpdate();
            }
        }
    }

    // ==========================================
    // 3. CONTROLLER - MVC
    // ==========================================

    public static class ProduksiController {

        private final ProduksiDAO dao = new ProduksiDAO();

        public ObservableList<Produksi> tampilkanData()
                throws SQLException {
            return dao.getAll();
        }

        public void tambahData(Produksi p)
                throws SQLException {
            dao.tambah(p);
        }

        public void ubahData(Produksi p)
                throws SQLException {
            dao.ubah(p);
        }

        public void hapusData(int id)
                throws SQLException {
            dao.hapus(id);
        }
    }

    // ==========================================
    // 4. VIEW - JAVAFX MULTI-VIEW
    // ==========================================

    private static void buatTampilan(Stage stage) {

        ProduksiController controller =
                new ProduksiController();

        Label status = new Label("Memeriksa koneksi database...");

        TableView<Produksi> tabel = new TableView<>();

        TableColumn<Produksi, Integer> colId =
                new TableColumn<>("ID");

        colId.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        TableColumn<Produksi, String> colTanggal =
                new TableColumn<>("Tanggal");

        colTanggal.setCellValueFactory(
                new PropertyValueFactory<>("tanggal"));

        TableColumn<Produksi, String> colTambak =
                new TableColumn<>("Nama Tambak");

        colTambak.setCellValueFactory(
                new PropertyValueFactory<>("namaTambak"));

        TableColumn<Produksi, Double> colJumlah =
                new TableColumn<>("Jumlah (Ton)");

        colJumlah.setCellValueFactory(
                new PropertyValueFactory<>("jumlah"));

        TableColumn<Produksi, String> colKeterangan =
                new TableColumn<>("Keterangan");

        colKeterangan.setCellValueFactory(
                new PropertyValueFactory<>("keterangan"));

        tabel.getColumns().addAll(
                colId, colTanggal, colTambak,
                colJumlah, colKeterangan
        );

        tabel.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        TextField txtTanggal = new TextField();
        txtTanggal.setPromptText("YYYY-MM-DD");

        TextField txtTambak = new TextField();
        txtTambak.setPromptText("Nama tambak");

        TextField txtJumlah = new TextField();
        txtJumlah.setPromptText("Jumlah produksi (Ton)");

        TextField txtKeterangan = new TextField();
        txtKeterangan.setPromptText("Keterangan");

        Label labelId = new Label("ID terpilih: -");

        Button btnTambah = new Button("Tambah");
        Button btnUbah = new Button("Ubah");
        Button btnHapus = new Button("Hapus");
        Button btnBersihkan = new Button("Bersihkan");
        Button btnMuat = new Button("Muat Ulang");

        final int[] idTerpilih = {-1};

        // READ
        Runnable muatData = () -> {
            try {
                tabel.setItems(controller.tampilkanData());
                status.setText("Data berhasil dimuat dari MySQL.");
            } catch (SQLException e) {
                status.setText("Gagal membaca data: " + e.getMessage());
            }
        };

        // KONEKSI DATABASE
        try (Connection conn = Koneksi.getKoneksi()) {
            if (conn != null && !conn.isClosed()) {
                status.setText("Terhubung dengan database SITAGAR.");
            }
        } catch (SQLException e) {
            status.setText("Koneksi gagal: " + e.getMessage());
        }

        // PILIH DATA PADA TABEL
        tabel.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, lama, baru) -> {

            if (baru != null) {
                idTerpilih[0] = baru.getId();

                labelId.setText("ID terpilih: " + baru.getId());
                txtTanggal.setText(baru.getTanggal());
                txtTambak.setText(baru.getNamaTambak());
                txtJumlah.setText(String.valueOf(baru.getJumlah()));
                txtKeterangan.setText(baru.getKeterangan());
            }
        });

        // CREATE
        btnTambah.setOnAction(e -> {
            try {
                Produksi p = ambilInput(
                        txtTanggal, txtTambak,
                        txtJumlah, txtKeterangan
                );

                controller.tambahData(p);
                muatData.run();
                bersihkanForm(idTerpilih, labelId,
                        txtTanggal, txtTambak,
                        txtJumlah, txtKeterangan);

                pesan("Berhasil", "Data produksi berhasil ditambahkan.");

            } catch (Exception ex) {
                pesan("Kesalahan", ex.getMessage());
            }
        });

        // UPDATE
        btnUbah.setOnAction(e -> {
            try {
                if (idTerpilih[0] == -1) {
                    throw new Exception("Pilih data yang ingin diubah.");
                }

                Produksi p = ambilInput(
                        txtTanggal, txtTambak,
                        txtJumlah, txtKeterangan
                );

                p.setId(idTerpilih[0]);

                controller.ubahData(p);
                muatData.run();

                bersihkanForm(idTerpilih, labelId,
                        txtTanggal, txtTambak,
                        txtJumlah, txtKeterangan);

                pesan("Berhasil", "Data produksi berhasil diubah.");

            } catch (Exception ex) {
                pesan("Kesalahan", ex.getMessage());
            }
        });

        // DELETE
        btnHapus.setOnAction(e -> {
            try {
                if (idTerpilih[0] == -1) {
                    throw new Exception("Pilih data yang ingin dihapus.");
                }

                Alert konfirmasi = new Alert(
                        Alert.AlertType.CONFIRMATION
                );

                konfirmasi.setTitle("Konfirmasi");
                konfirmasi.setHeaderText("Hapus Data Produksi?");
                konfirmasi.setContentText(
                        "Apakah kamu yakin ingin menghapus data ini?"
                );

                if (konfirmasi.showAndWait().orElse(
                        ButtonType.CANCEL) == ButtonType.OK) {

                    controller.hapusData(idTerpilih[0]);
                    muatData.run();

                    bersihkanForm(idTerpilih, labelId,
                            txtTanggal, txtTambak,
                            txtJumlah, txtKeterangan);

                    pesan("Berhasil", "Data berhasil dihapus.");
                }

            } catch (Exception ex) {
                pesan("Kesalahan", ex.getMessage());
            }
        });

        // CLEAR FORM
        btnBersihkan.setOnAction(e -> {
            bersihkanForm(idTerpilih, labelId,
                    txtTanggal, txtTambak,
                    txtJumlah, txtKeterangan);
        });

        // RELOAD
        btnMuat.setOnAction(e -> muatData.run());

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(12));

        form.add(new Label("Tanggal:"), 0, 0);
        form.add(txtTanggal, 1, 0);

        form.add(new Label("Nama Tambak:"), 0, 1);
        form.add(txtTambak, 1, 1);

        form.add(new Label("Jumlah (Ton):"), 0, 2);
        form.add(txtJumlah, 1, 2);

        form.add(new Label("Keterangan:"), 0, 3);
        form.add(txtKeterangan, 1, 3);

        form.add(labelId, 1, 4);

        HBox tombol = new HBox(
                8, btnTambah, btnUbah,
                btnHapus, btnBersihkan, btnMuat
        );

        VBox halamanProduksi = new VBox(
                12, form, tombol, tabel, status
        );

        halamanProduksi.setPadding(new Insets(15));

        // VIEW KEDUA: PENJELASAN MVC
        Label judulMVC = new Label("Arsitektur MVC SITAGAR");
        judulMVC.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TextArea penjelasanMVC = new TextArea(
                "MODEL\n"
                + "Class Produksi menyimpan atribut dan data produksi.\n\n"
                + "VIEW\n"
                + "Komponen JavaFX menampilkan form dan tabel.\n\n"
                + "CONTROLLER\n"
                + "ProduksiController mengatur proses pengelolaan data.\n\n"
                + "DAO\n"
                + "ProduksiDAO menjalankan perintah SQL ke MySQL."
        );

        penjelasanMVC.setEditable(false);
        penjelasanMVC.setWrapText(true);

        VBox halamanMVC = new VBox(
                15, judulMVC, penjelasanMVC
        );

        halamanMVC.setPadding(new Insets(20));

        // VIEW KETIGA: KONEKSI DATABASE
        Label judulDatabase =
                new Label("Koneksi Java dan MySQL");

        Label informasiDatabase = new Label(
                "Database: db_tambak_garam\n"
                + "Tabel: tblproduksi\n"
                + "Driver: MySQL Connector/J\n"
                + "Koneksi: Koneksi.getKoneksi()"
        );

        VBox halamanDatabase = new VBox(
                15, judulDatabase, informasiDatabase, status
        );

        halamanDatabase.setPadding(new Insets(20));

        // MULTI-VIEW MENGGUNAKAN TABPANE
        Tab tabProduksi = new Tab("Data Produksi", halamanProduksi);
        Tab tabMVC = new Tab("Arsitektur MVC", halamanMVC);
        Tab tabDatabase = new Tab("Koneksi Database", halamanDatabase);

        tabProduksi.setClosable(false);
        tabMVC.setClosable(false);
        tabDatabase.setClosable(false);

        TabPane tabPane = new TabPane(
                tabProduksi, tabMVC, tabDatabase
        );

        VBox root = new VBox(12, tabPane);
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root, 1000, 650);

        stage.setTitle("Materi 9 - Koneksi Java dan Database MySQL");
        stage.setScene(scene);
        stage.show();

        muatData.run();
    }

    // ==========================================
    // 5. METHOD PENDUKUNG
    // ==========================================

    private static Produksi ambilInput(
            TextField tanggal,
            TextField tambak,
            TextField jumlah,
            TextField keterangan) throws Exception {

        if (tanggal.getText().trim().isEmpty()
                || tambak.getText().trim().isEmpty()
                || jumlah.getText().trim().isEmpty()) {

            throw new Exception("Tanggal, tambak, dan jumlah wajib diisi.");
        }

        double nilaiJumlah = Double.parseDouble(
                jumlah.getText().trim()
        );

        if (nilaiJumlah < 0) {
            throw new Exception("Jumlah tidak boleh negatif.");
        }

        return new Produksi(
                0,
                tanggal.getText().trim(),
                tambak.getText().trim(),
                nilaiJumlah,
                keterangan.getText().trim()
        );
    }

    private static void bersihkanForm(
            int[] id,
            Label labelId,
            TextField tanggal,
            TextField tambak,
            TextField jumlah,
            TextField keterangan) {

        id[0] = -1;
        labelId.setText("ID terpilih: -");

        tanggal.clear();
        tambak.clear();
        jumlah.clear();
        keterangan.clear();
    }

    private static void pesan(String judul, String isi) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(isi);

        alert.showAndWait();
    }

    // ==========================================
    // 6. JAVAFX APPLICATION
    // ==========================================

    @Override
    public void start(Stage stage) {
        buatTampilan(stage);
    }

    public static void tampilkanContoh() {
        Stage stage = new Stage();
        buatTampilan(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
