package foodorder;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginPage extends JFrame {
    // Database connection details
    private static final String DB_URL = "jdbc:mysql://localhost:3306/foodorder_db";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "951348@dD"; // 🔹 Change this!

    public LoginPage() {
        setTitle("Login - Food Ordering");
        setSize(720, 360);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Color darkTeak = new Color(92, 64, 51);
        Color lightWood = new Color(222, 184, 135);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(lightWood);

        JPanel twoCols = new JPanel(new GridLayout(1, 2));
        twoCols.setBackground(lightWood);

        // -------- USER LOGIN PANEL --------
        JPanel userPanel = new JPanel(new GridBagLayout());
        userPanel.setBackground(lightWood);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);

        JLabel uTitle = new JLabel("User Login");
        uTitle.setForeground(darkTeak);
        uTitle.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        userPanel.add(uTitle, gbc);

        gbc.gridwidth = 1;
        JLabel userLabel = new JLabel("Username:");
        userLabel.setForeground(darkTeak);
        JTextField usernameField = new JTextField(12);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(darkTeak);
        JPasswordField passwordField = new JPasswordField(12);

        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.LINE_END;
        userPanel.add(userLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        userPanel.add(usernameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.LINE_END;
        userPanel.add(passLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        userPanel.add(passwordField, gbc);

        // Buttons
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(lightWood);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBackground(darkTeak);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBackground(new Color(139, 69, 19));
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setFocusPainted(false);

        btnPanel.add(loginBtn);
        btnPanel.add(registerBtn);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        userPanel.add(btnPanel, gbc);

        // Login button action
        loginBtn.addActionListener(e -> {
            String user = usernameField.getText().trim();
            String pass = new String(passwordField.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter both username and password!");
                return;
            }

            if (checkUserLogin(user, pass)) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                dispose();
                new MenuPage(); // Redirect to MenuPage
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password!");
            }
        });

        // Register button → go to registration page
        registerBtn.addActionListener(e -> {
            dispose();
            new RegistrationPage();
        });

        // -------- ADMIN LOGIN PANEL --------
        JPanel adminPanel = new JPanel(new GridBagLayout());
        adminPanel.setBackground(lightWood);
        GridBagConstraints g2 = new GridBagConstraints();
        g2.insets = new Insets(8, 8, 8, 8);

        JLabel aTitle = new JLabel("Admin Login");
        aTitle.setForeground(darkTeak);
        aTitle.setFont(new Font("Arial", Font.BOLD, 18));
        g2.gridx = 0; g2.gridy = 0; g2.gridwidth = 2;
        adminPanel.add(aTitle, g2);

        g2.gridwidth = 1;
        JLabel adminUserLabel = new JLabel("Username:");
        adminUserLabel.setForeground(darkTeak);
        JTextField adminUserField = new JTextField(12);

        JLabel adminPassLabel = new JLabel("Password:");
        adminPassLabel.setForeground(darkTeak);
        JPasswordField adminPassField = new JPasswordField(12);

        g2.gridx = 0; g2.gridy = 1; g2.anchor = GridBagConstraints.LINE_END;
        adminPanel.add(adminUserLabel, g2);
        g2.gridx = 1; g2.anchor = GridBagConstraints.LINE_START;
        adminPanel.add(adminUserField, g2);

        g2.gridx = 0; g2.gridy = 2; g2.anchor = GridBagConstraints.LINE_END;
        adminPanel.add(adminPassLabel, g2);
        g2.gridx = 1; g2.anchor = GridBagConstraints.LINE_START;
        adminPanel.add(adminPassField, g2);

        JButton adminLoginBtn = new JButton("Admin Login");
        adminLoginBtn.setBackground(darkTeak);
        adminLoginBtn.setForeground(Color.WHITE);
        adminLoginBtn.setFocusPainted(false);

        g2.gridx = 0; g2.gridy = 3; g2.gridwidth = 2; g2.anchor = GridBagConstraints.CENTER;
        adminPanel.add(adminLoginBtn, g2);

        // Admin login button action
        adminLoginBtn.addActionListener(e -> {
            String adminUser = adminUserField.getText().trim();
            String adminPass = new String(adminPassField.getPassword());

            if ("admin".equals(adminUser) && "admin123".equals(adminPass)) {
                JOptionPane.showMessageDialog(this, "Admin Login Successful!");
                dispose();
                new AdminPage();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid admin credentials. Use admin / admin123");
            }
        });

        // Add both panels to the main layout
        twoCols.add(userPanel);
        twoCols.add(adminPanel);
        main.add(twoCols, BorderLayout.CENTER);

        add(main);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ---------- DATABASE LOGIN CHECK ----------
    private boolean checkUserLogin(String username, String password) {
        boolean isValid = false;

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                isValid = true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }

        return isValid;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginPage::new);
    }
}
