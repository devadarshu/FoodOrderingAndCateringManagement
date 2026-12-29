package foodorder.db;

import java.sql.*;
import java.util.List;
import java.util.Objects;

/**
 * OrderDAO - simple DAO to create orders and order_items.
 *
 * Usage:
 *   List<OrderDAO.OrderItem> items = ...
 *   int orderId = OrderDAO.createOrder(userId, name, address, mobile, email, paymentMethod, total, items);
 */
public class OrderDAO {

    public static List<String> getAllOrdersSummary() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    // Simple DTO for items
    public static class OrderItem {
        public final String dishName;
        public final double price;
        public final int quantity;
        public final double subtotal;

        public OrderItem(String dishName, double price, int quantity) {
            this.dishName = dishName;
            this.price = price;
            this.quantity = quantity;
            this.subtotal = price * quantity;
        }
    }

    /**
     * Create an order with provided items. Returns generated order id (>0) on success or -1 on failure.
     *
     * @param userId        Integer user id or null
     * @param customerName  customer name
     * @param address       address
     * @param mobile        mobile number
     * @param email         email address
     * @param paymentMethod payment method string
     * @param total         total amount
     * @param items         list of OrderItem
     * @return generated order id or -1 on failure
     */
    public static int createOrder(Integer userId,
                                  String customerName,
                                  String address,
                                  String mobile,
                                  String email,
                                  String paymentMethod,
                                  double total,
                                  List<OrderItem> items) {

        Objects.requireNonNull(customerName, "customerName required");
        Objects.requireNonNull(address, "address required");
        if (items == null || items.isEmpty()) {
            System.err.println("No items provided for order.");
            return -1;
        }

        String insertOrderSql = "INSERT INTO orders (user_id, customer_name, address, mobile, email, payment_method, total, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        String insertItemSql = "INSERT INTO order_items (order_id, dish_name, price, quantity, subtotal) VALUES (?, ?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement orderStmt = null;
        PreparedStatement itemStmt = null;
        ResultSet generatedKeys = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            orderStmt = conn.prepareStatement(insertOrderSql, Statement.RETURN_GENERATED_KEYS);
            if (userId == null) orderStmt.setNull(1, Types.INTEGER); else orderStmt.setInt(1, userId);
            orderStmt.setString(2, customerName);
            orderStmt.setString(3, address);
            orderStmt.setString(4, mobile);
            orderStmt.setString(5, email);
            orderStmt.setString(6, paymentMethod);
            orderStmt.setDouble(7, total);
            orderStmt.setString(8, "PLACED");

            int affected = orderStmt.executeUpdate();
            if (affected == 0) {
                conn.rollback();
                System.err.println("Creating order failed, no rows affected.");
                return -1;
            }

            generatedKeys = orderStmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                int orderId = generatedKeys.getInt(1);

                // Insert items
                itemStmt = conn.prepareStatement(insertItemSql);
                for (OrderItem it : items) {
                    itemStmt.setInt(1, orderId);
                    itemStmt.setString(2, it.dishName);
                    itemStmt.setDouble(3, it.price);
                    itemStmt.setInt(4, it.quantity);
                    itemStmt.setDouble(5, it.subtotal);
                    itemStmt.addBatch();
                }
                int[] itemResults = itemStmt.executeBatch();
                // Basic check: all items inserted
                for (int r : itemResults) {
                    if (r == Statement.EXECUTE_FAILED) {
                        conn.rollback();
                        System.err.println("Failed to insert order items.");
                        return -1;
                    }
                }

                conn.commit();
                return orderId;
            } else {
                conn.rollback();
                System.err.println("Creating order failed, no ID obtained.");
                return -1;
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            try { if (conn != null) conn.rollback(); } catch (SQLException ignored) {}
            return -1;
        } finally {
            try { if (generatedKeys != null) generatedKeys.close(); } catch (Exception ignored) {}
            try { if (orderStmt != null) orderStmt.close(); } catch (Exception ignored) {}
            try { if (itemStmt != null) itemStmt.close(); } catch (Exception ignored) {}
            try { if (conn != null) conn.setAutoCommit(true); } catch (Exception ignored) {}
            // Note: do NOT close conn here if DBConnection manages a shared connection; DBConnection.getConnection() returns same connection
            // If DBConnection returns a new connection each time you SHOULD close it here. Adjust based on your DBConnection implementation.
        }
    }
}
