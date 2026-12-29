package foodorder;

import javax.swing.*;
import java.awt.*;

public class TrackingPage extends JFrame {

    public TrackingPage() {
        setTitle("Order Tracking");
        setSize(600, 460);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Color darkTeak = new Color(78, 52, 46);     // #4E342E
        Color lightWood = new Color(215, 204, 200); // #D7CCC8

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(lightWood);

        JLabel heading = new JLabel("Your Order is Being Prepared...", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setForeground(darkTeak);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createRigidArea(new Dimension(0, 16)));
        panel.add(heading);
        panel.add(Box.createRigidArea(new Dimension(0, 12)));

        JLabel gifLabel;
        java.net.URL gifUrl = getClass().getResource("/images/preparing_1.gif");
        if (gifUrl != null) {
            gifLabel = new JLabel(new ImageIcon(gifUrl));
        } else {
            gifLabel = new JLabel("[Preparing animation missing]");
        }
        gifLabel.setPreferredSize(new Dimension(300, 200));
        gifLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(gifLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 18)));

        JLabel status = new JLabel("Preparing your delicious order ...", SwingConstants.CENTER);
        status.setFont(new Font("Arial", Font.PLAIN, 16));
        status.setForeground(darkTeak);
        status.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(status);

        panel.add(Box.createRigidArea(new Dimension(0, 18)));

        JButton customerCareBtn = new JButton("Customer Care");
        customerCareBtn.setBackground(darkTeak);
        customerCareBtn.setForeground(Color.WHITE);
        customerCareBtn.setFocusPainted(false);
        customerCareBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        customerCareBtn.addActionListener(e -> new CustomerCarePage());

        panel.add(customerCareBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 12)));

        // ✅ New Button - Order History
        JButton orderHistoryBtn = new JButton("View Order History");
        orderHistoryBtn.setBackground(new Color(102, 66, 43));
        orderHistoryBtn.setForeground(Color.WHITE);
        orderHistoryBtn.setFocusPainted(false);
        orderHistoryBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        orderHistoryBtn.addActionListener(e -> new OrderHistoryPage());

        panel.add(orderHistoryBtn);

        add(panel);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
