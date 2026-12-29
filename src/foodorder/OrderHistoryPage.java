package foodorder;

import javax.swing.*;
import java.awt.*;

/**
 * OrderHistoryPage – shows a list of all previously placed orders
 * (stored in OrderStorage.previousOrders).
 */
public class OrderHistoryPage extends JFrame {

    public OrderHistoryPage() {
        setTitle("Order History");
        setSize(600, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Colors for consistent theme
        Color darkTeak = new Color(92, 64, 51);
        Color lightWood = new Color(222, 184, 135);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(lightWood);

        // Header label
        JLabel headerLabel = new JLabel("Your Previous Orders", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(darkTeak);
        headerLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        // List to display orders
        DefaultListModel<String> orderListModel = new DefaultListModel<>();
        for (String orderSummary : OrderStorage.previousOrders) {
            orderListModel.addElement(orderSummary);
        }

        JList<String> orderList = new JList<>(orderListModel);
        orderList.setFont(new Font("Monospaced", Font.PLAIN, 14));
        orderList.setBackground(new Color(255, 248, 230));
        orderList.setForeground(darkTeak);
        orderList.setSelectionBackground(new Color(210, 180, 140));
        orderList.setSelectionForeground(Color.BLACK);

        JScrollPane scrollPane = new JScrollPane(orderList);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Buttons panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(lightWood);

        JButton backBtn = new JButton("Back to Menu");
        backBtn.setBackground(darkTeak);
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setPreferredSize(new Dimension(140, 36));

        backBtn.addActionListener(e -> {
            dispose();
            new MenuPage();
        });

        buttonPanel.add(backBtn);

        mainPanel.add(headerLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(OrderHistoryPage::new);
    }
}
