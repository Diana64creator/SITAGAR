
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.TreeSet;

public class DashboardFX {

    private static final String NAVY = "#142D46";
    private static final String NAVY_LIGHT = "#1E415F";
    private static final String BG = "#F4F7FB";
    private static final String TEAL = "#009688";
    private static final String BLUE = "#168CBA";
    private static final String PANEL_BG = "#EAF1F7";

    private static BorderPane root;
    private static Stage stage;

    private static Label lblTambak;
    private static Label lblProduksi;
    private static Label lblPanen;
    private static Label lblStok;
    private static Label lblPenjualan;
    private static Label lblKeuangan;

    private static BarChart<String, Number> grafik;
    private static VBox aktivitasContainer;

    private static ComboBox<Integer> pilihanTahun;

    private static int tahunDipilih =
            java.time.Year.now().getValue();

    // =====================================
    // MENAMPILKAN DASHBOARD
    // =====================================

    public static void tampilkan(
            Stage primaryStage,
            String username) {

        stage = primaryStage;
        root = new BorderPane();

        root.setLeft(buatSidebar(username));
        root.setCenter(buatAreaDashboard());

        // UKURAN DASHBOARD 1100 x 700
        Scene scene = new Scene(root, 1100, 700);

        stage.setTitle("SITAGAR - Dashboard");
        stage.setScene(scene);

        stage.setWidth(1100);
        stage.setHeight(700);

        stage.setMinWidth(1000);
        stage.setMinHeight(650);

        stage.setResizable(true);
        stage.centerOnScreen();
        stage.show();

        muatDataDashboard();
    }

    // =====================================
    // AREA DASHBOARD DENGAN SCROLL
    // =====================================

    private static ScrollPane buatAreaDashboard() {

        ScrollPane scroll = new ScrollPane(
                buatDashboard()
        );

        scroll.setFitToWidth(true);
        scroll.setFitToHeight(false);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setStyle(
                "-fx-background-color: " + BG + ";"
                + "-fx-background: " + BG + ";"
        );

        return scroll;
    }

    // =====================================
    // SIDEBAR
    // =====================================

    private static VBox buatSidebar(String username) {

        VBox sidebar = new VBox(7);

        sidebar.setPrefWidth(190);
        sidebar.setMinWidth(190);
        sidebar.setMaxWidth(190);

        sidebar.setPadding(
                new Insets(15, 11, 12, 11)
        );

        sidebar.setStyle(
                "-fx-background-color: " + NAVY + ";"
        );

        Label logo = new Label("SITAGAR");

        logo.setFont(Font.font("Arial", 23));
        logo.setTextFill(Color.WHITE);
        logo.setStyle("-fx-font-weight: bold;");

        Label keterangan = new Label(
                "Manajemen Tambak Garam"
        );

        keterangan.setFont(Font.font("Arial", 10));
        keterangan.setTextFill(
                Color.web("#C7D3DF")
        );

        VBox identitas = new VBox(
                3,
                logo,
                keterangan
        );

        identitas.setPadding(
                new Insets(3, 4, 12, 4)
        );

        Label menuLabel = new Label("MENU UTAMA");

        menuLabel.setTextFill(
                Color.web("#AABACA")
        );

        menuLabel.setFont(Font.font("Arial", 10));
        menuLabel.setPadding(new Insets(3, 4, 3, 4));

        Button dashboardButton =
                buatMenu("⌂", "Dashboard");

        Button tambakButton =
                buatMenu("▤", "Data Tambak");

        Button produksiButton =
                buatMenu("⚙", "Produksi");

        Button panenButton =
                buatMenu("🌾", "Panen");

        Button stokButton =
                buatMenu("▣", "Stok Garam");

        Button penjualanButton =
                buatMenu("🛒", "Penjualan");

        Button keuanganButton =
                buatMenu("💰", "Keuangan");

        dashboardButton.setOnAction(e -> {
            root.setCenter(buatAreaDashboard());
            muatDataDashboard();
        });

        tambakButton.setOnAction(e ->
                Materi10FX.tampilkanContoh()
        );

        produksiButton.setOnAction(e ->
                ProduksiFX.tampilkanContoh()
        );

        panenButton.setOnAction(e ->
                PanenFX.tampilkanContoh()
        );

        stokButton.setOnAction(e ->
                StokFX.tampilkanContoh()
        );

        penjualanButton.setOnAction(e ->
                PenjualanFX.tampilkanContoh()
        );

        keuanganButton.setOnAction(e ->
                KeuanganFX.tampilkanContoh()
        );

        VBox menu = new VBox(
                5,
                dashboardButton,
                tambakButton,
                produksiButton,
                panenButton,
                stokButton,
                penjualanButton,
                keuanganButton
        );

        // PENGISI RUANG AGAR TOMBOL KELUAR DI BAWAH
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Label userLabel = new Label(
                "Login sebagai: " + username
        );

        userLabel.setTextFill(Color.WHITE);
        userLabel.setFont(Font.font("Arial", 11));

        Button keluarButton =
                buatMenu("↪", "Keluar");

        keluarButton.setStyle(
                "-fx-background-color: #A83D45;"
                + "-fx-text-fill: white;"
                + "-fx-background-radius: 6;"
                + "-fx-padding: 7 10 7 10;"
                + "-fx-cursor: hand;"
        );

        keluarButton.setOnAction(e -> {
            stage.close();
        });

        sidebar.getChildren().addAll(
                identitas,
                menuLabel,
                menu,
                spacer,
                userLabel,
                keluarButton
        );

        return sidebar;
    }

    // =====================================
    // TOMBOL MENU
    // =====================================

    private static Button buatMenu(
            String simbol,
            String nama) {

        Button button = new Button();

        Label icon = new Label(simbol);

        icon.setFont(Font.font("Arial", 15));
        icon.setTextFill(Color.WHITE);
        icon.setMinWidth(23);
        icon.setAlignment(Pos.CENTER);

        Label teks = new Label(nama);

        teks.setFont(Font.font("Arial", 12));
        teks.setTextFill(Color.WHITE);

        HBox isi = new HBox(8, icon, teks);
        isi.setAlignment(Pos.CENTER_LEFT);

        button.setGraphic(isi);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);

        button.setStyle(
                "-fx-background-color: transparent;"
                + "-fx-background-radius: 6;"
                + "-fx-padding: 7 10 7 10;"
                + "-fx-cursor: hand;"
        );

        button.setOnMouseEntered(e ->
                button.setStyle(
                        "-fx-background-color: " + NAVY_LIGHT + ";"
                        + "-fx-background-radius: 6;"
                        + "-fx-padding: 7 10 7 10;"
                        + "-fx-cursor: hand;"
                )
        );

        button.setOnMouseExited(e ->
                button.setStyle(
                        "-fx-background-color: transparent;"
                        + "-fx-background-radius: 6;"
                        + "-fx-padding: 7 10 7 10;"
                        + "-fx-cursor: hand;"
                )
        );

        return button;
    }

    // =====================================
    // HALAMAN DASHBOARD
    // =====================================

    private static VBox buatDashboard() {

        VBox content = new VBox(16);

        content.setPadding(new Insets(22));

        content.setStyle(
                "-fx-background-color: " + BG + ";"
        );

        Label judul = new Label(
                "Selamat Datang di SITAGAR"
        );

        judul.setFont(Font.font("Arial", 22));
        judul.setTextFill(Color.web(NAVY));
        judul.setStyle("-fx-font-weight: bold;");

        Label tanggal = new Label(
                "Dashboard Manajemen Tambak Garam"
        );

        tanggal.setFont(Font.font("Arial", 12));
        tanggal.setTextFill(
                Color.web("#718096")
        );

        VBox heading = new VBox(
                5,
                judul,
                tanggal
        );

        // KARTU INFORMASI

        GridPane cards = new GridPane();

        cards.setHgap(14);
        cards.setVgap(14);

        for (int i = 0; i < 3; i++) {

            ColumnConstraints column =
                    new ColumnConstraints();

            column.setPercentWidth(33.33);

            cards.getColumnConstraints().add(column);
        }

        lblTambak = new Label("0");
        lblProduksi = new Label("0,00 Ton");
        lblPanen = new Label("0,00 Ton");
        lblStok = new Label("0,00 Ton");
        lblPenjualan = new Label("0");
        lblKeuangan = new Label("0");

        cards.add(
                buatKartu("Total Tambak", lblTambak),
                0, 0
        );

        cards.add(
                buatKartu("Produksi (Ton)", lblProduksi),
                1, 0
        );

        cards.add(
                buatKartu("Panen (Ton)", lblPanen),
                2, 0
        );

        cards.add(
                buatKartu("Stok Garam (Ton)", lblStok),
                0, 1
        );

        cards.add(
                buatKartu("Penjualan", lblPenjualan),
                1, 1
        );

        cards.add(
                buatKartu("Keuangan", lblKeuangan),
                2, 1
        );

        // GRAFIK DAN AKTIVITAS

        HBox bagianBawah = new HBox(
                14,
                buatPanelGrafik(),
                buatPanelAktivitas()
        );

        bagianBawah.setAlignment(Pos.TOP_LEFT);

        VBox.setVgrow(
                bagianBawah,
                Priority.ALWAYS
        );

        content.getChildren().addAll(
                heading,
                cards,
                bagianBawah
        );

        return content;
    }

    // =====================================
    // KARTU INFORMASI
    // =====================================

    private static VBox buatKartu(
            String judul,
            Label nilai) {

        Label nama = new Label(judul);

        nama.setFont(Font.font("Arial", 13));
        nama.setTextFill(
                Color.web("#718096")
        );

        nilai.setFont(Font.font("Arial", 24));
        nilai.setTextFill(Color.web(NAVY));
        nilai.setStyle("-fx-font-weight: bold;");

        VBox kartu = new VBox(
                13,
                nama,
                nilai
        );

        kartu.setPadding(new Insets(17));
        kartu.setMinHeight(105);
        kartu.setMaxWidth(Double.MAX_VALUE);

        kartu.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 10;"
                + "-fx-border-color: #E3E9F0;"
                + "-fx-border-radius: 10;"
        );

        return kartu;
    }

    // =====================================
    // AKSEN TEAL
    // =====================================

    private static Region buatAksen() {

        Region aksen = new Region();

        aksen.setPrefHeight(4);
        aksen.setMinHeight(4);
        aksen.setMaxWidth(Double.MAX_VALUE);

        aksen.setStyle(
                "-fx-background-color: " + TEAL + ";"
        );

        return aksen;
    }

    // =====================================
    // PANEL GRAFIK
    // =====================================

    private static VBox buatPanelGrafik() {

        Label judul = new Label(
                "Produksi dan Panen"
        );

        judul.setFont(Font.font("Arial", 15));
        judul.setTextFill(Color.web(NAVY));
        judul.setStyle("-fx-font-weight: bold;");

        Label labelTahun = new Label("Tahun:");

        labelTahun.setFont(Font.font("Arial", 11));
        labelTahun.setTextFill(
                Color.web("#526273")
        );

        pilihanTahun = new ComboBox<>();

        pilihanTahun.setPromptText("Pilih tahun");
        pilihanTahun.setPrefWidth(105);

        pilihanTahun.setStyle(
                "-fx-background-color: white;"
                + "-fx-border-color: #D5E3EE;"
                + "-fx-border-radius: 5;"
                + "-fx-background-radius: 5;"
        );

        HBox barisTahun = new HBox(
                8,
                labelTahun,
                pilihanTahun
        );

        barisTahun.setAlignment(Pos.CENTER_LEFT);

        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Bulan");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Ton");
        yAxis.setForceZeroInRange(true);

        grafik = new BarChart<>(xAxis, yAxis);

        grafik.setTitle(null);
        grafik.setLegendVisible(true);
        grafik.setAnimated(false);
        grafik.setCategoryGap(10);
        grafik.setBarGap(3);
        grafik.setMinHeight(190);
        grafik.setPrefHeight(210);

        grafik.setStyle(
                "-fx-background-color: transparent;"
                + "-fx-padding: 5;"
        );

        pilihanTahun.setOnAction(e -> {

            Integer tahun = pilihanTahun.getValue();

            if (tahun != null) {

                tahunDipilih = tahun;

                muatGrafik();
            }
        });

        VBox panel = new VBox(
                10,
                buatAksen(),
                judul,
                barisTahun,
                grafik
        );

        panel.setPadding(new Insets(14));
        panel.setPrefWidth(390);
        panel.setMinWidth(260);

        panel.setStyle(
                "-fx-background-color: " + PANEL_BG + ";"
                + "-fx-background-radius: 10;"
                + "-fx-border-color: #D5E3EE;"
                + "-fx-border-radius: 10;"
        );

        HBox.setHgrow(panel, Priority.ALWAYS);

        return panel;
    }

    // =====================================
    // MEMUAT PILIHAN TAHUN
    // =====================================

    private static void muatPilihanTahun() {

        if (pilihanTahun == null) return;

        TreeSet<Integer> daftarTahun =
                new TreeSet<>(
                        java.util.Collections.reverseOrder()
                );

        int tahunSekarang =
                java.time.Year.now().getValue();

        daftarTahun.add(tahunSekarang);

        String sql =
                "SELECT YEAR(tanggal) AS tahun "
                + "FROM tblproduksi "
                + "WHERE tanggal IS NOT NULL "
                + "UNION "
                + "SELECT YEAR(tanggal) AS tahun "
                + "FROM tblpanen "
                + "WHERE tanggal IS NOT NULL";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) return;

            try (
                    PreparedStatement ps =
                            conn.prepareStatement(sql);

                    ResultSet rs = ps.executeQuery()
            ) {

                while (rs.next()) {

                    int tahun = rs.getInt("tahun");

                    if (tahun > 0) {
                        daftarTahun.add(tahun);
                    }
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Gagal mengambil daftar tahun: "
                    + e.getMessage()
            );
        }

        pilihanTahun.setItems(
                FXCollections.observableArrayList(
                        daftarTahun
                )
        );

        if (daftarTahun.contains(tahunDipilih)) {

            pilihanTahun.setValue(tahunDipilih);

        } else {

            tahunDipilih = tahunSekarang;
            pilihanTahun.setValue(tahunDipilih);
        }
    }

    // =====================================
    // PANEL AKTIVITAS TERBARU
    // =====================================

    private static VBox buatPanelAktivitas() {

        Label judul = new Label(
                "Aktivitas Terbaru"
        );

        judul.setFont(Font.font("Arial", 15));
        judul.setTextFill(Color.web(NAVY));
        judul.setStyle("-fx-font-weight: bold;");

        aktivitasContainer = new VBox(9);

        Label kosong = new Label(
                "Memuat aktivitas..."
        );

        kosong.setTextFill(
                Color.web("#718096")
        );

        aktivitasContainer.getChildren().add(kosong);

        ScrollPane scroll =
                new ScrollPane(aktivitasContainer);

        scroll.setFitToWidth(true);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setStyle(
                "-fx-background-color: transparent;"
                + "-fx-background: transparent;"
        );

        scroll.setPrefHeight(190);

        VBox panel = new VBox(
                10,
                buatAksen(),
                judul,
                scroll
        );

        panel.setPadding(new Insets(14));
        panel.setPrefWidth(290);
        panel.setMinWidth(220);

        panel.setStyle(
                "-fx-background-color: " + PANEL_BG + ";"
                + "-fx-background-radius: 10;"
                + "-fx-border-color: #D5E3EE;"
                + "-fx-border-radius: 10;"
        );

        return panel;
    }

    // =====================================
    // MEMUAT GRAFIK BERDASARKAN TAHUN
    // DATA DALAM TON
    // =====================================

    private static void muatGrafik() {

        if (grafik == null) return;
        if (pilihanTahun == null) return;

        Integer tahun = pilihanTahun.getValue();

        if (tahun == null) return;

        grafik.getData().clear();

        String[] bulan = {
                "Jan", "Feb", "Mar", "Apr",
                "Mei", "Jun", "Jul", "Agu",
                "Sep", "Okt", "Nov", "Des"
        };

        double[] dataProduksi = new double[12];
        double[] dataPanen = new double[12];

        ambilDataBulanan(
                "tblproduksi",
                dataProduksi,
                tahun
        );

        ambilDataBulanan(
                "tblpanen",
                dataPanen,
                tahun
        );

        XYChart.Series<String, Number> produksi =
                new XYChart.Series<>();

        produksi.setName("Produksi");

        XYChart.Series<String, Number> panen =
                new XYChart.Series<>();

        panen.setName("Panen");

        for (int i = 0; i < 12; i++) {

            produksi.getData().add(
                    new XYChart.Data<>(
                            bulan[i],
                            dataProduksi[i]
                    )
            );

            panen.getData().add(
                    new XYChart.Data<>(
                            bulan[i],
                            dataPanen[i]
                    )
            );
        }

        grafik.getData().addAll(
                produksi,
                panen
        );

        for (XYChart.Data<String, Number> data
                : produksi.getData()) {

            data.nodeProperty().addListener(
                    (obs, lama, node) -> {

                        if (node != null) {

                            node.setStyle(
                                    "-fx-bar-fill: " + BLUE + ";"
                            );
                        }
                    }
            );
        }

        for (XYChart.Data<String, Number> data
                : panen.getData()) {

            data.nodeProperty().addListener(
                    (obs, lama, node) -> {

                        if (node != null) {

                            node.setStyle(
                                    "-fx-bar-fill: " + TEAL + ";"
                            );
                        }
                    }
            );
        }
    }

    // =====================================
    // MENGAMBIL DATA BULANAN
    // =====================================

    private static void ambilDataBulanan(
            String namaTabel,
            double[] hasil,
            int tahun) {

        if (!namaTabel.equals("tblproduksi")
                && !namaTabel.equals("tblpanen")) {

            return;
        }

        String sql =
                "SELECT MONTH(tanggal) AS bulan, "
                + "COALESCE(SUM(jumlah), 0) AS total "
                + "FROM " + namaTabel
                + " WHERE YEAR(tanggal) = ? "
                + "GROUP BY MONTH(tanggal)";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) return;

            try (
                    PreparedStatement ps =
                            conn.prepareStatement(sql)
            ) {

                ps.setInt(1, tahun);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        int bulan = rs.getInt("bulan");

                        if (bulan >= 1 && bulan <= 12) {

                            hasil[bulan - 1] =
                                    rs.getDouble("total");
                        }
                    }
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Gagal memuat grafik "
                    + namaTabel + ": " + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // =====================================
    // MEMUAT AKTIVITAS TERBARU
    // =====================================

    private static void muatAktivitas() {

        if (aktivitasContainer == null) return;

        aktivitasContainer.getChildren().clear();

        String sql =
                "SELECT created_at_sort, id_sort, "
                + "tanggal_tampil, aktivitas, detail "
                + "FROM ("

                + "SELECT created_at AS created_at_sort, "
                + "id AS id_sort, "
                + "DATE_FORMAT(tanggal, '%d/%m/%Y') "
                + "AS tanggal_tampil, "
                + "'Produksi' AS aktivitas, "
                + "CONCAT('Tambak: ', nama_tambak, "
                + " ' | ', FORMAT(jumlah, 2), ' Ton') "
                + "AS detail "
                + "FROM tblproduksi "

                + "UNION ALL "

                + "SELECT created_at AS created_at_sort, "
                + "id AS id_sort, "
                + "DATE_FORMAT(tanggal, '%d/%m/%Y') "
                + "AS tanggal_tampil, "
                + "'Panen' AS aktivitas, "
                + "CONCAT('Tambak: ', nama_tambak, "
                + " ' | ', FORMAT(jumlah, 2), ' Ton') "
                + "AS detail "
                + "FROM tblpanen "

                + "UNION ALL "

                + "SELECT created_at AS created_at_sort, "
                + "id AS id_sort, "
                + "DATE_FORMAT(tanggal, '%d/%m/%Y') "
                + "AS tanggal_tampil, "
                + "'Penjualan' AS aktivitas, "
                + "CONCAT('Pembeli: ', pembeli, "
                + " ' | ', FORMAT(jumlah, 2), ' Kg') "
                + "AS detail "
                + "FROM tblpenjualan "

                + "UNION ALL "

                + "SELECT created_at AS created_at_sort, "
                + "id AS id_sort, "
                + "DATE_FORMAT(tanggal, '%d/%m/%Y') "
                + "AS tanggal_tampil, "
                + "'Keuangan' AS aktivitas, "
                + "CONCAT(jenis, ' | ', keterangan, "
                + " ' | Rp ', FORMAT(jumlah, 0)) "
                + "AS detail "
                + "FROM tblkeuangan "

                + ") AS semua_aktivitas "

                + "ORDER BY created_at_sort DESC, "
                + "id_sort DESC LIMIT 8";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) {

                tampilkanAktivitasKosong(
                        "Koneksi database tidak tersedia."
                );

                return;
            }

            try (
                    PreparedStatement ps =
                            conn.prepareStatement(sql);

                    ResultSet rs = ps.executeQuery()
            ) {

                boolean adaData = false;

                while (rs.next()) {

                    adaData = true;

                    String tanggal =
                            rs.getString("tanggal_tampil");

                    String aktivitas =
                            rs.getString("aktivitas");

                    String detail =
                            rs.getString("detail");

                    aktivitasContainer.getChildren().add(
                            buatBarisAktivitas(
                                    tanggal,
                                    aktivitas,
                                    detail
                            )
                    );
                }

                if (!adaData) {

                    tampilkanAktivitasKosong(
                            "Belum ada aktivitas tercatat."
                    );
                }
            }

        } catch (Exception e) {

            tampilkanAktivitasKosong(
                    "Aktivitas belum dapat dimuat."
            );

            System.out.println(
                    "Gagal memuat aktivitas: "
                    + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // =====================================
    // TAMPILAN SETIAP AKTIVITAS
    // =====================================

    private static VBox buatBarisAktivitas(
            String tanggal,
            String aktivitas,
            String detail) {

        Label nama = new Label(aktivitas);

        nama.setFont(Font.font("Arial", 12));
        nama.setStyle("-fx-font-weight: bold;");
        nama.setTextFill(Color.web(NAVY));

        Label waktu = new Label(tanggal);

        waktu.setFont(Font.font("Arial", 10));
        waktu.setTextFill(
                Color.web("#718096")
        );

        Label keterangan = new Label(detail);

        keterangan.setFont(Font.font("Arial", 10));
        keterangan.setTextFill(
                Color.web("#526273")
        );

        keterangan.setWrapText(true);

        VBox baris = new VBox(
                4,
                nama,
                waktu,
                keterangan
        );

        baris.setPadding(new Insets(9));
        baris.setMaxWidth(Double.MAX_VALUE);

        baris.setStyle(
                "-fx-background-color: white;"
                + "-fx-background-radius: 7;"
                + "-fx-border-color: #D5E3EE;"
                + "-fx-border-radius: 7;"
        );

        return baris;
    }

    // =====================================
    // AKTIVITAS KOSONG
    // =====================================

    private static void tampilkanAktivitasKosong(
            String pesan) {

        if (aktivitasContainer == null) return;

        aktivitasContainer.getChildren().clear();

        Label label = new Label(pesan);

        label.setFont(Font.font("Arial", 11));
        label.setTextFill(
                Color.web("#718096")
        );

        label.setWrapText(true);

        aktivitasContainer.getChildren().add(label);
    }

    // =====================================
    // MENGHITUNG JUMLAH DATA
    // =====================================

    private static double hitungData(String tabel) {

        String[] tabelDiizinkan = {
                "tbltambak",
                "tblpenjualan",
                "tblkeuangan"
        };

        boolean valid = false;

        for (String nama : tabelDiizinkan) {

            if (nama.equals(tabel)) {
                valid = true;
                break;
            }
        }

        if (!valid) return 0;

        String sql =
                "SELECT COUNT(*) FROM " + tabel;

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) return 0;

            try (
                    PreparedStatement ps =
                            conn.prepareStatement(sql);

                    ResultSet rs = ps.executeQuery()
            ) {

                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Gagal menghitung "
                    + tabel + ": " + e.getMessage()
            );
        }

        return 0;
    }

    // =====================================
    // MENGHITUNG TAMBAK STUDI KASUS PT TLL
    // =====================================

    private static int hitungTambakStudiKasus() {

        String sql =
                "SELECT COUNT(*) FROM tbltambak "
                + "WHERE nama_tambak = ? AND lokasi = ?";

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) return 0;

            try (
                    PreparedStatement ps =
                            conn.prepareStatement(sql)
            ) {

                ps.setString(1, "PT TLL");
                ps.setString(2, "Desa Nunkurus");

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Gagal menghitung tambak: "
                    + e.getMessage()
            );
        }

        return 0;
    }

    // =====================================
    // MENGHITUNG TOTAL TON
    // =====================================

    private static double hitungTon(String tabel) {

        String[] tabelDiizinkan = {
                "tblproduksi",
                "tblpanen",
                "tblstok"
        };

        boolean valid = false;

        for (String nama : tabelDiizinkan) {

            if (nama.equals(tabel)) {
                valid = true;
                break;
            }
        }

        if (!valid) return 0;

        String sql =
                "SELECT COALESCE(SUM(jumlah), 0) "
                + "FROM " + tabel;

        try {

            Connection conn = Koneksi.getKoneksi();

            if (conn == null) return 0;

            try (
                    PreparedStatement ps =
                            conn.prepareStatement(sql);

                    ResultSet rs = ps.executeQuery()
            ) {

                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Gagal menghitung Ton "
                    + tabel + ": " + e.getMessage()
            );
        }

        return 0;
    }

    // =====================================
    // FORMAT ANGKA TON
    // =====================================

    private static String formatTon(double nilai) {

        DecimalFormatSymbols simbol =
                new DecimalFormatSymbols(
                        Locale.forLanguageTag("id-ID")
                );

        DecimalFormat format =
                new DecimalFormat("#,##0.00", simbol);

        return format.format(nilai) + " Ton";
    }

    // =====================================
    // MEMUAT DATA DASHBOARD
    // =====================================

    public static void muatDataDashboard() {

        if (lblTambak == null) return;

        try {

            lblTambak.setText(
                    String.valueOf(
                            hitungTambakStudiKasus()
                    )
            );

            lblProduksi.setText(
                    formatTon(
                            hitungTon("tblproduksi")
                    )
            );

            lblPanen.setText(
                    formatTon(
                            hitungTon("tblpanen")
                    )
            );

            lblStok.setText(
                    formatTon(
                            hitungTon("tblstok")
                    )
            );

            lblPenjualan.setText(
                    String.valueOf(
                            (long) hitungData("tblpenjualan")
                    )
            );

            lblKeuangan.setText(
                    String.valueOf(
                            (long) hitungData("tblkeuangan")
                    )
            );

            muatPilihanTahun();
            muatGrafik();
            muatAktivitas();

        } catch (Exception e) {

            System.out.println(
                    "Gagal memuat data dashboard: "
                    + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}
