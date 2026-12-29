package foodorder;

import javax.swing.*;
import java.awt.*;
import foodorder.db.UserDAO;

public class RegistrationPage extends JFrame {
    public RegistrationPage() {
        setTitle("Register - Food Ordering");
        setSize(420, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Color darkTeak = new Color(92, 64, 51);
        Color lightWood = new Color(222, 184, 135);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(lightWood);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(lightWood);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);

        JLabel title = new JLabel("Create your account");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(darkTeak);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        form.add(title, gbc);

        gbc.gridwidth = 1;
        JLabel userLabel = new JLabel("Username:");
        userLabel.setForeground(darkTeak);
        JTextField userField = new JTextField(15);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(darkTeak);
        JPasswordField passField = new JPasswordField(15);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setForeground(darkTeak);
        JTextField emailField = new JTextField(15);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setForeground(darkTeak);
        JTextField phoneField = new JTextField(15);

        JLabel dobLabel = new JLabel("Date of Birth (YYYY-MM-DD):");
        dobLabel.setForeground(darkTeak);
        JTextField dobField = new JTextField(10);

        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.LINE_END;
        form.add(userLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        form.add(userField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.LINE_END;
        form.add(passLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        form.add(passField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.anchor = GridBagConstraints.LINE_END;
        form.add(emailLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        form.add(emailField, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.anchor = GridBagConstraints.LINE_END;
        form.add(phoneLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        form.add(phoneField, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.anchor = GridBagConstraints.LINE_END;
        form.add(dobLabel, gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        form.add(dobField, gbc);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBackground(darkTeak);
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setFocusPainted(false);
        registerBtn.setPreferredSize(new Dimension(120, 35));

        JButton loginBtn = new JButton("Login");
        loginBtn.setBackground(new Color(150, 111, 51));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setPreferredSize(new Dimension(120, 35));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(lightWood);
        buttonPanel.add(registerBtn);
        buttonPanel.add(loginBtn);

        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        form.add(buttonPanel, gbc);

        // 🔹 Register button action
        registerBtn.addActionListener(e -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword());
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String dob = dobField.getText().trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter username and password.");
                return;
            }

            boolean success = UserDAO.registerUser(username, password, email, phone, dob);
            if (success) {
                JOptionPane.showMessageDialog(this, "Registration successful! Please login.");
                dispose();
                new LoginPage();
            } else {
                JOptionPane.showMessageDialog(this, "Username already exists or registration failed!");
            }
        });

        // 🔹 Go to login page
        loginBtn.addActionListener(e -> {
            dispose();
            new LoginPage();
        });

        main.add(form, BorderLayout.CENTER);
        add(main);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
