package foodorder.db;

import foodordering.models.Dish;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MenuDAO: get/add/remove dishes
 */
public class MenuDAO {

    public static List<Dish> getAllDishes() {
        List<Dish> list = new ArrayList<>();
        String sql = "SELECT id, name, description, price, image_path FROM dishes ORDER BY id";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Dish d = new Dish(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getDouble("price"),
                        rs.getString("image_path")
                );
                list.add(d);
            }
        } catch (SQLException e) {
            System.err.println("MenuDAO.getAllDishes: " + e.getMessage());
        }
        return list;
    }

    public static boolean addDish(String name, String desc, double price, String imagePath) {
        String sql = "INSERT INTO dishes (name, description, price, image_path) VALUES (?, ?, ?, ?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, desc);
            ps.setDouble(3, price);
            ps.setString(4, imagePath);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("MenuDAO.addDish: " + e.getMessage());
            return false;
        }
    }

    public static boolean removeDishById(int id) {
        String sql = "DELETE FROM dishes WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            int r = ps.executeUpdate();
            return r > 0;
        } catch (SQLException e) {
            System.err.println("MenuDAO.removeDishById: " + e.getMessage());
            return false;
        }
    }
}
