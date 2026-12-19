
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {

    // Konfigurasi database SITAGAR
    private static final String URL =
            "jdbc:mysql://127.0.0.1:3306/db_tambak_garam"
            + "?useSSL=false"
            + "&allowPublicKeyRetrieval=true"
            + "&serverTimezone=Asia/Jakarta"
            + "&connectTimeout=5000";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Method untuk menghubungkan Java dengan MySQL
    public static Connection getKoneksi() throws SQLException {

        try {
            // Memanggil driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Membuat koneksi database
            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

        } catch (ClassNotFoundException e) {

            throw new SQLException(
                    "Driver MySQL tidak ditemukan. "
                    + "Periksa MySQL Connector/J.",
                    e
            );
        }
    }

    // Method untuk menguji koneksi database
    public static void tesKoneksi() {

        try (Connection conn = getKoneksi()) {

            if (conn != null && !conn.isClosed()) {
                System.out.println(
                        "Koneksi database SITAGAR berhasil!"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Koneksi database gagal: "
                    + e.getMessage()
            );
        }
    }
}
