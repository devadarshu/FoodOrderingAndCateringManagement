package foodorder.db;

import java.sql.*;

public class UserDAO {

    // Register new user
    public static boolean registerUser(String username, String password, String email, String phone, String dob) {
        String sql = "INSERT INTO users (username, password, email, phone, dob) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, dob);
            ps.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Username already exists!");
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Validate login
    public static boolean validateLogin(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next(); // returns true if a record is found
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
