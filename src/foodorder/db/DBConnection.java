package foodorder.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection - single place to change DB URL/credentials.
 * Edit USER and PASS to your MySQL credentials.
 */
public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/foodorder_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Kolkata";
    private static final String USER = "root";       // <-- change
    private static final String PASS = "951348@dD";   // <-- change

    private static Connection conn;

    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            conn = DriverManager.getConnection(URL, USER, PASS);
        }
        return conn;
    }

    public static void closeQuiet(AutoCloseable ac) {
        if (ac == null) return;
        try { ac.close(); } catch (Exception ignored) {}
    }
}
