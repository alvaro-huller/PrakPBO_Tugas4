package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDB {
    private static Connection koneksi;

    public static Connection getConnection() throws SQLException {
        if (koneksi == null || koneksi.isClosed()) {
            try {
                String url = "jdbc:mysql://localhost:3306/movie_db";
                String user = "root"; 
                String pass = ""; 
                
                Class.forName("com.mysql.cj.jdbc.Driver");
                koneksi = DriverManager.getConnection(url, user, pass);
            } catch (ClassNotFoundException e) {
                System.err.println("Driver MySQL tidak ditemukan: " + e.getMessage());
            }
        }
        return koneksi;
    }
}
