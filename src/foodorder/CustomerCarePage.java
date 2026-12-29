package foodorder;

import javax.swing.*;
import java.awt.*;

public class CustomerCarePage extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;

    public CustomerCarePage() {
        setTitle("Customer Care");
        setSize(520, 420);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Color darkTeak = new Color(92, 64, 51);
        Color lightWood = new Color(222, 184, 135);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(lightWood);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane scroll = new JScrollPane(chatArea);

        JPanel bottom = new JPanel(new BorderLayout(8,8));
        bottom.setBackground(lightWood);
        inputField = new JTextField();
        JButton send = new JButton("Send");
        send.setBackground(darkTeak);
        send.setForeground(Color.WHITE);
        send.setFocusPainted(false);

        bottom.add(inputField, BorderLayout.CENTER);
        bottom.add(send, BorderLayout.EAST);

        send.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());

        main.add(scroll, BorderLayout.CENTER);
        main.add(bottom, BorderLayout.SOUTH);

        // Welcome
        appendBot("Hello! I'm Customer Care. Ask about your order, payment or delivery. Example: Where is my order?");

        add(main);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void appendBot(String text) {
        chatArea.append("Care: " + text + "\n\n");
    }

    private void appendUser(String text) {
        chatArea.append("You: " + text + "\n");
    }

    // Very simple rule-based replies
    private void sendMessage() {
        String text = inputField.getText().trim();
        if (text.isEmpty()) return;
        appendUser(text);
        inputField.setText("");

        String t = text.toLowerCase();
        if (t.contains("where") && t.contains("order")) {
            appendBot("Your order is being prepared. Expected delivery in ~30-45 minutes. For exact tracking use the tracking ID (if provided).");
        } else if (t.contains("payment") || t.contains("card") || t.contains("upi")) {
            appendBot("If payment failed, please try again or contact your bank. For card issues, confirm CVV/expiry. For UPI, ensure the UPI ID is correct.");
        } else if (t.contains("cancel")) {
            appendBot("To cancel an order, open the app and go to Orders -> Cancel. If the order is already preparing, cancellation might not be possible.");
        } else if (t.contains("contact") || t.contains("phone") || t.contains("support")) {
            appendBot("You can call our support at 1800-123-FOOD (example). We're available 9:00–21:00.");
        } else {
            appendBot("Thanks for the message. Our team will respond soon. For quick help, mention order ID or describe the issue (payment/delivery/cancellation).");
        }
    }
}
