
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.security.MessageDigest;
import java.security.SecureRandom;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.SecretKeyFactory;
import java.util.Base64;

public class LoginFX extends Application {

    private static final String DB_URL =
        "jdbc:mysql://127.0.0.1:3306/db_tambak_garam"
        + "?useSSL=false&allowPublicKeyRetrieval=true"
        + "&serverTimezone=Asia/Jakarta&connectTimeout=5000";

    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    private static final int ITERATIONS = 120000;
    private static final int KEY_LENGTH = 256;

    private Stage primaryStage;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;

        Label title = new Label("SITAGAR");
        title.setFont(Font.font("Arial", 30));
        title.setTextFill(Color.web("#142D46"));
        title.setStyle("-fx-font-weight: bold;");

        Label subtitle = new Label("Sistem Informasi Manajemen Tambak Garam");
        subtitle.setFont(Font.font("Arial", 12));
        subtitle.setTextFill(Color.web("#718096"));

        Label loginTitle = new Label("Login");
        loginTitle.setFont(Font.font("Arial", 23));
        loginTitle.setTextFill(Color.web("#142D46"));
        loginTitle.setStyle("-fx-font-weight: bold;");

        Label usernameLabel = new Label("Username");
        usernameLabel.setFont(Font.font("Arial", 13));

        TextField usernameField = new TextField();
        usernameField.setPromptText("Masukkan username");
        usernameField.setPrefHeight(42);
        usernameField.setStyle(
            "-fx-background-radius: 7;"
            + "-fx-border-radius: 7;"
            + "-fx-border-color: #D5DEE8;"
            + "-fx-padding: 10;"
        );

        Label passwordLabel = new Label("Password");
        passwordLabel.setFont(Font.font("Arial", 13));

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Masukkan password");
        passwordField.setPrefHeight(42);
        passwordField.setStyle(
            "-fx-background-radius: 7;"
            + "-fx-border-radius: 7;"
            + "-fx-border-color: #D5DEE8;"
            + "-fx-padding: 10;"
        );

        TextField visiblePassword = new TextField();
        visiblePassword.setPromptText("Masukkan password");
        visiblePassword.setPrefHeight(42);
        visiblePassword.setManaged(false);
        visiblePassword.setVisible(false);
        visiblePassword.setStyle(
            "-fx-background-radius: 7;"
            + "-fx-border-radius: 7;"
            + "-fx-border-color: #D5DEE8;"
            + "-fx-padding: 10;"
        );

        Button eyeButton = new Button("👁");
        eyeButton.setPrefHeight(42);
        eyeButton.setMinWidth(45);
        eyeButton.setStyle(
            "-fx-background-color: #EAF0F6;"
            + "-fx-background-radius: 7;"
            + "-fx-cursor: hand;"
        );

        eyeButton.setOnAction(e -> {
            if (passwordField.isVisible()) {
                visiblePassword.setText(passwordField.getText());
                passwordField.setVisible(false);
                passwordField.setManaged(false);
                visiblePassword.setVisible(true);
                visiblePassword.setManaged(true);
            } else {
                passwordField.setText(visiblePassword.getText());
                visiblePassword.setVisible(false);
                visiblePassword.setManaged(false);
                passwordField.setVisible(true);
                passwordField.setManaged(true);
            }
        });

        StackPane passwordStack = new StackPane(
            passwordField, visiblePassword
        );

        HBox passwordBox = new HBox(8, passwordStack, eyeButton);
        passwordBox.setAlignment(Pos.CENTER);

        HBox.setHgrow(passwordStack, Priority.ALWAYS);

        Label messageLabel = new Label();
        messageLabel.setTextFill(Color.web("#D64545"));
        messageLabel.setFont(Font.font("Arial", 12));

        Button loginButton = new Button("LOGIN");
        loginButton.setPrefHeight(45);
        loginButton.setMaxWidth(Double.MAX_VALUE);
        loginButton.setStyle(
            "-fx-background-color: #2D73BE;"
            + "-fx-text-fill: white;"
            + "-fx-font-size: 14px;"
            + "-fx-font-weight: bold;"
            + "-fx-background-radius: 7;"
            + "-fx-cursor: hand;"
        );

        loginButton.setOnAction(e -> {
            String username = usernameField.getText().trim();

            String password = passwordField.isVisible()
                ? passwordField.getText()
                : visiblePassword.getText();

            if (username.isEmpty() || password.isEmpty()) {
                messageLabel.setText(
                    "Username dan password harus diisi."
                );
                return;
            }

            loginButton.setDisable(true);
            messageLabel.setText("Memeriksa akun...");

            boolean berhasil = cekLogin(username, password);

            loginButton.setDisable(false);

            if (berhasil) {
                messageLabel.setTextFill(Color.web("#16845B"));
                messageLabel.setText("Login berhasil.");

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Login Berhasil");
                alert.setHeaderText(null);
                alert.setContentText(
                    "Selamat datang di SITAGAR, " + username + "!"
                );
                alert.showAndWait();

DashboardFX.tampilkan(primaryStage, username);
            } else {
                messageLabel.setTextFill(Color.web("#D64545"));
                messageLabel.setText(
                    "Username atau password salah."
                );
            }
        });

        VBox form = new VBox(
            10,
            loginTitle,
            usernameLabel,
            usernameField,
            passwordLabel,
            passwordBox,
            messageLabel,
            loginButton
        );

        form.setPadding(new Insets(25));
        form.setStyle(
            "-fx-background-color: white;"
            + "-fx-background-radius: 12;"
        );

        form.setMaxWidth(390);

        VBox mainContent = new VBox(
            8,
            title,
            subtitle,
            new Region(),
            form
        );

        mainContent.setAlignment(Pos.CENTER);
        mainContent.setPadding(new Insets(35));
        mainContent.setStyle("-fx-background-color: #F4F7FB;");

        VBox.setVgrow(mainContent.getChildren().get(2), Priority.ALWAYS);

        Scene scene = new Scene(mainContent, 850, 600);

        stage.setTitle("SITAGAR - Login");
        stage.setScene(scene);
        stage.setMinWidth(650);
        stage.setMinHeight(500);
        stage.centerOnScreen();
        stage.show();
    }

    private boolean cekLogin(String username, String password) {
        String sql = """
            SELECT password_hash, salt, role
            FROM tbluser
            WHERE username = ?
        """;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection conn = DriverManager.getConnection(
                    DB_URL, DB_USER, DB_PASSWORD);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, username);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        return false;
                    }

                    String hashDatabase = rs.getString("password_hash");
                    String saltDatabase = rs.getString("salt");
                    String role = rs.getString("role");

                    if (!"admin".equalsIgnoreCase(role)) {
                        return false;
                    }

                    byte[] salt = Base64.getDecoder()
                        .decode(saltDatabase);

                    byte[] hashInput = buatHash(password, salt);

                    byte[] hashAsli = Base64.getDecoder()
                        .decode(hashDatabase);

                    return MessageDigest.isEqual(
                        hashAsli, hashInput
                    );
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Kesalahan Database");
            alert.setHeaderText("Login tidak dapat diproses");
            alert.setContentText(
                "Periksa koneksi MySQL dan struktur tabel tbluser."
            );
            alert.showAndWait();

            return false;
        }
    }

    private byte[] buatHash(String password, byte[] salt)
            throws Exception {

        PBEKeySpec spec = new PBEKeySpec(
            password.toCharArray(),
            salt,
            ITERATIONS,
            KEY_LENGTH
        );

        try {
            SecretKeyFactory factory =
                SecretKeyFactory.getInstance(
                    "PBKDF2WithHmacSHA256"
                );

            return factory.generateSecret(spec).getEncoded();

        } finally {
            spec.clearPassword();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

