package util;

import java.sql.*;

/**
 * Koneksi ke MySQL (XAMPP). Database & tabel dibuat OTOMATIS jika belum ada.
 * Ubah USER / PASS di bawah jika MySQL Anda memakai password.
 */
public class Koneksi {
    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DB   = "db_laundry";
    private static final String USER = "root";
    private static final String PASS = "";

    private static Connection conn;

    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            siapkanDatabase();
            conn = DriverManager.getConnection(
                "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB + "?useSSL=false&allowPublicKeyRetrieval=true",
                USER, PASS);
        }
        return conn;
    }

    private static void siapkanDatabase() throws SQLException {
        try (Connection c = DriverManager.getConnection(
                "jdbc:mysql://" + HOST + ":" + PORT + "/?useSSL=false&allowPublicKeyRetrieval=true", USER, PASS);
             Statement st = c.createStatement()) {
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB);
            st.executeUpdate("USE " + DB);
            st.executeUpdate("CREATE TABLE IF NOT EXISTS pelanggan ("
                + "id INT AUTO_INCREMENT PRIMARY KEY,"
                + "nama VARCHAR(100) NOT NULL,"
                + "alamat VARCHAR(200),"
                + "no_hp VARCHAR(20))");
            st.executeUpdate("CREATE TABLE IF NOT EXISTS pesanan ("
                + "id INT AUTO_INCREMENT PRIMARY KEY,"
                + "id_pelanggan INT NOT NULL,"
                + "jenis_layanan VARCHAR(50),"
                + "berat DOUBLE,"
                + "total DOUBLE,"
                + "status VARCHAR(20) DEFAULT 'Proses',"
                + "tgl_masuk DATE,"
                + "FOREIGN KEY (id_pelanggan) REFERENCES pelanggan(id) ON DELETE CASCADE)");
        }
    }
}
