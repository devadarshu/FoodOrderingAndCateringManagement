package foodorder;

import foodorder.db.OrderDAO;
import foodordering.models.CartItem;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class CheckoutPage extends JFrame {
    public CheckoutPage() {
        setTitle("Checkout");
        setSize(520, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Colors
        Color darkTeak = new Color(92, 64, 51);
        Color lightWood = new Color(222, 184, 135);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(lightWood);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(lightWood);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setForeground(darkTeak);
        JTextField nameField = new JTextField(18);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setForeground(darkTeak);
        JTextField addressField = new JTextField(18);

        JLabel mobileLabel = new JLabel("Mobile:");
        mobileLabel.setForeground(darkTeak);
        JTextField mobileField = new JTextField(12);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setForeground(darkTeak);
        JTextField emailField = new JTextField(18);

        JLabel paymentLabel = new JLabel("Payment Method:");
        paymentLabel.setForeground(darkTeak);
        JComboBox<String> paymentBox = new JComboBox<>(new String[]{"Cash on Delivery", "Card", "UPI"});

        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(nameLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(addressLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(addressField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(mobileLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(mobileField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(emailLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(emailField, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(paymentLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(paymentBox, gbc);

        // Place Order button
        JButton placeOrderBtn = new JButton("Place Order");
        placeOrderBtn.setBackground(darkTeak);
        placeOrderBtn.setForeground(Color.WHITE);
        placeOrderBtn.setFocusPainted(false);
        placeOrderBtn.setPreferredSize(new Dimension(160, 36));

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(placeOrderBtn, gbc);

        // Listener: collects items from MenuPage.cart, calls OrderDAO.createOrder, updates OrderStorage
        placeOrderBtn.addActionListener(e -> {
            // Basic validation
            if (nameField.getText().trim().isEmpty() || addressField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter name and address.");
                return;
            }

            // Use the public static cart from MenuPage
            List<CartItem> cartItems = MenuPage.cart;
            if (cartItems == null || cartItems.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Your cart is empty.");
                return;
            }

            // Build order items for DAO
            List<OrderDAO.OrderItem> items = new ArrayList<>();
            double total = 0.0;
            for (CartItem ci : cartItems) {
                String dishName = ci.getDish().getName();
                double price = ci.getDish().getPrice();
                int qty = ci.getQuantity();
                OrderDAO.OrderItem oi = new OrderDAO.OrderItem(dishName, price, qty);
                items.add(oi);
                total += oi.subtotal;
            }

            Integer userId = null; // no login implemented yet
            String customerName = nameField.getText().trim();
            String address = addressField.getText().trim();
            String mobile = mobileField.getText().trim();
            String email = emailField.getText().trim();
            String paymentMethod = (String) paymentBox.getSelectedItem();

            int orderId = OrderDAO.createOrder(userId, customerName, address, mobile, email, paymentMethod, total, items);
            if (orderId > 0) {
                // Save a readable summary in OrderStorage (so OrderHistoryPage shows it)
                StringBuilder sb = new StringBuilder();
                sb.append("Order#").append(orderId).append("\n");
                sb.append("Name: ").append(customerName).append("\n");
                sb.append("Total: ₹").append(total).append("\n");
                sb.append("Items:\n");
                for (OrderDAO.OrderItem oi : items) {
                    sb.append(" - ").append(oi.dishName).append(" x").append(oi.quantity).append(" = ₹").append(oi.subtotal).append("\n");
                }
                OrderStorage.previousOrders.add(sb.toString());

                JOptionPane.showMessageDialog(this, "Order Placed Successfully! Order ID: " + orderId);

                // clear cart
                MenuPage.cart.clear();

                dispose();
                new TrackingPage();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to place order. Try again.");
            }
        });

        mainPanel.add(formPanel, BorderLayout.CENTER);
        add(mainPanel);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
