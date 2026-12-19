
import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.input.KeyCode;

public class Materi8FX {

    public static void tampilkanContoh() {

        // 1. JENDELA (STAGE)
        Stage stage = new Stage();

        stage.setTitle("Materi 8 - Java GUI");

        // Judul aplikasi
        Label judul = new Label("SITAGAR - Java GUI");
        judul.setFont(Font.font("Arial", 22));

        Label ikon = new Label("🧂");
        ikon.setFont(Font.font(35));

        // 2. MENU
        Menu menuFile = new Menu("File");

        MenuItem menuBaru = new MenuItem("Baru");
        MenuItem menuKeluar = new MenuItem("Keluar");

        menuFile.getItems().addAll(
                menuBaru,
                new SeparatorMenuItem(),
                menuKeluar
        );

        Menu menuBantuan = new Menu("Bantuan");

        MenuItem menuTentang = new MenuItem("Tentang");

        menuBantuan.getItems().add(menuTentang);

        MenuBar menuBar = new MenuBar(
                menuFile,
                menuBantuan
        );

        // 3. KOTAK TEKS
        Label labelNama = new Label("Masukkan Nama Tambak:");

        TextField inputNama = new TextField();
        inputNama.setPromptText("Contoh: PT TLL");

        // 4. TOMBOL
        Button tombolTampil = new Button("Tampilkan");
        Button tombolBersihkan = new Button("Bersihkan");

        // Label hasil
        Label hasil = new Label("Hasil akan ditampilkan di sini.");
        hasil.setWrapText(true);

        // INTERAKSI MOUSE: KLIK TOMBOL
        tombolTampil.setOnAction(event -> {

            String nama = inputNama.getText().trim();

            if (nama.isEmpty()) {
                hasil.setText("Silakan masukkan nama tambak!");
            } else {
                hasil.setText(
                        "Nama Tambak: " + nama
                        + "\nData berhasil ditampilkan."
                );
            }
        });

        tombolBersihkan.setOnAction(event -> {
            inputNama.clear();
            hasil.setText("Hasil akan ditampilkan di sini.");
        });

        // INTERAKSI KEYBOARD: TOMBOL ENTER
        inputNama.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                tombolTampil.fire();
            }
        });

        // AKSI MENU
        menuBaru.setOnAction(event -> {
            inputNama.clear();
            hasil.setText("Form baru siap digunakan.");
        });

        menuKeluar.setOnAction(event -> stage.close());

        menuTentang.setOnAction(event -> {

            Alert alert = new Alert(
                    Alert.AlertType.INFORMATION
            );

            alert.setTitle("Tentang Aplikasi");
            alert.setHeaderText("SITAGAR - Java GUI");
            alert.setContentText(
                    "Contoh penerapan Java GUI menggunakan JavaFX."
            );

            alert.showAndWait();
        });

        // LAYOUT
        VBox form = new VBox(12);

        form.setPadding(new Insets(20));
        form.setAlignment(Pos.CENTER_LEFT);

        HBox header = new HBox(12, ikon, judul);
        header.setAlignment(Pos.CENTER);

        HBox tombol = new HBox(10);
        tombol.getChildren().addAll(
                tombolTampil,
                tombolBersihkan
        );

        form.getChildren().addAll(
                header,
                new Separator(),
                labelNama,
                inputNama,
                tombol,
                new Separator(),
                hasil
        );

        BorderPane root = new BorderPane();

        root.setTop(menuBar);
        root.setCenter(form);

        // SCENE DAN STAGE
        Scene scene = new Scene(root, 500, 350);

        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
