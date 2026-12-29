package foodorder;

import foodordering.models.CartItem;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CartPage extends JFrame {
    private List<CartItem> cart;
    private JPanel cartPanel;
    private JLabel totalLabel; // keep one label

    public CartPage(List<CartItem> cart) {
        this.cart = cart;
        setTitle("Cart");
        setSize(600, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Colors: Dark Teak + Light Wood
        Color darkTeak = new Color(92, 64, 51);
        Color lightWood = new Color(222, 184, 135);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(lightWood);

        cartPanel = new JPanel();
        cartPanel.setLayout(new BoxLayout(cartPanel, BoxLayout.Y_AXIS));
        cartPanel.setBackground(lightWood);

        JScrollPane scrollPane = new JScrollPane(cartPanel);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Total + Checkout Panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(lightWood);

        totalLabel = new JLabel("Total: ₹0", SwingConstants.CENTER);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setForeground(darkTeak);

        JButton checkoutBtn = new JButton("Proceed to Checkout");
        checkoutBtn.setBackground(darkTeak);
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.setFocusPainted(false);
        checkoutBtn.setPreferredSize(new Dimension(200, 35));

        checkoutBtn.addActionListener(e -> {
            dispose();
            new CheckoutPage();
        });

        bottomPanel.add(totalLabel, BorderLayout.NORTH);
        bottomPanel.add(checkoutBtn, BorderLayout.SOUTH);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        refreshCart(); // build cart items
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void refreshCart() {
        cartPanel.removeAll();
        double total = 0;

        for (CartItem item : cart) {
            JPanel row = new JPanel(new GridBagLayout());
            row.setBackground(new Color(245, 222, 179)); // lighter wood for rows
            row.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(5, 10, 5, 10);

            // Product Name
            JLabel nameLabel = new JLabel(item.getDish().getName());
            nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
            nameLabel.setForeground(new Color(92, 64, 51));
            gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
            row.add(nameLabel, gbc);

            // Quantity controls
            JPanel qtyPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
            qtyPanel.setBackground(new Color(245, 222, 179));

            JButton minusBtn = new JButton("-");
            JTextField qtyField = new JTextField(String.valueOf(item.getQuantity()), 3);
            qtyField.setHorizontalAlignment(JTextField.CENTER);
            qtyField.setEditable(false);
            JButton plusBtn = new JButton("+");

            styleQtyButton(minusBtn);
            styleQtyButton(plusBtn);

            qtyPanel.add(minusBtn);
            qtyPanel.add(qtyField);
            qtyPanel.add(plusBtn);

            gbc.gridx = 1; gbc.gridy = 0;
            row.add(qtyPanel, gbc);

            // Price
            JLabel priceLabel = new JLabel("₹" + item.getTotalPrice());
            priceLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            priceLabel.setForeground(Color.BLACK);
            gbc.gridx = 2; gbc.gridy = 0; gbc.anchor = GridBagConstraints.EAST;
            row.add(priceLabel, gbc);

            // Action listeners for +/- buttons
            minusBtn.addActionListener(e -> {
                int qty = item.getQuantity();
                if (qty > 1) {
                    item.setQuantity(qty - 1);
                } else {
                    cart.remove(item); // remove if 0
                }
                refreshCart();
            });

            plusBtn.addActionListener(e -> {
                item.setQuantity(item.getQuantity() + 1);
                refreshCart();
            });

            cartPanel.add(row);
            total += item.getTotalPrice();
        }

        // ✅ Update existing total label instead of recreating it
        totalLabel.setText("Total: ₹" + total);

        cartPanel.revalidate();
        cartPanel.repaint();
    }

    private void styleQtyButton(JButton btn) {
        btn.setPreferredSize(new Dimension(40, 25));
        btn.setBackground(new Color(92, 64, 51));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
    }
}
