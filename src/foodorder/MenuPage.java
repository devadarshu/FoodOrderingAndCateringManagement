package foodorder;

import foodordering.models.Dish;
import foodordering.models.CartItem;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MenuPage extends JFrame {
    // shared & mutable menu so AdminPage can update it
    public static java.util.List<Dish> menuList = new ArrayList<>();
    public static List<CartItem> cart = new ArrayList<>();
    private JPanel dishPanel;

    public MenuPage() {
        setTitle("Menu - Food Ordering");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Color darkTeak = new Color(78, 52, 46);     // nicer border color
        Color lightWood = new Color(215, 204, 200); // background

        // Initialize menuList only once
        if (menuList.isEmpty()) {
            loadDefaultDishes();
        }

        dishPanel = new JPanel();
        dishPanel.setLayout(new GridLayout(0, 2, 15, 15));
        dishPanel.setBackground(lightWood);

        refreshMenuItems();

        JScrollPane scrollPane = new JScrollPane(dishPanel);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomBar.setBackground(lightWood);

        JButton cartBtn = new JButton("Go to Cart");
        cartBtn.setBackground(darkTeak);
        cartBtn.setForeground(Color.WHITE);
        cartBtn.setFocusPainted(false);
        cartBtn.addActionListener(e -> {
            dispose();
            new CartPage(cart);
        });

        JButton adminOpenBtn = new JButton("Open Admin (for admins)");
        adminOpenBtn.setBackground(new Color(92, 64, 51));
        adminOpenBtn.setForeground(Color.WHITE);
        adminOpenBtn.setFocusPainted(false);

        // ✅ Added admin-login prompt before opening AdminPage
        adminOpenBtn.addActionListener(e -> {
            JPanel panel = new JPanel(new GridLayout(2, 2, 6, 6));
            JTextField userField = new JTextField();
            JPasswordField passField = new JPasswordField();

            panel.add(new JLabel("Username:"));
            panel.add(userField);
            panel.add(new JLabel("Password:"));
            panel.add(passField);

            int result = JOptionPane.showConfirmDialog(
                    this,
                    panel,
                    "Admin Login",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (result == JOptionPane.OK_OPTION) {
                String username = userField.getText().trim();
                String password = new String(passField.getPassword());

                if ("admin".equals(username) && "admin123".equals(password)) {
                    JOptionPane.showMessageDialog(this, "Login Successful!");
                    // open admin dashboard
                    new AdminPage();
                } else {
                    JOptionPane.showMessageDialog(this, "Error! Wrong username or password.");
                }
            }
        });

        bottomBar.add(adminOpenBtn);
        bottomBar.add(cartBtn);

        add(bottomBar, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadDefaultDishes() {
        // NOTE: keep path names matching your images folder on classpath (/images/name.jpg)
        menuList.add(new Dish("Margherita Pizza", "Cheesy and delicious", 250, "/images/margherita_pizza.jpg"));
        menuList.add(new Dish("Paneer Tikka Pizza", "Paneer tikka topping spicy", 499, "/images/paneer_tikka_pizza.jpg"));
        menuList.add(new Dish("Veggie Burger", "Veg patty with lettuce & tomato", 189, "/images/veggie_burger.jpg"));
        menuList.add(new Dish("Chicken Burger", "Grilled chicken & cheese", 249, "/images/chicken_burger.jpg"));
        menuList.add(new Dish("Masala Dosa", "Crispy dosa with potato masala", 129, "/images/masala_dosa.jpg"));
        menuList.add(new Dish("Paneer Butter Masala", "Rich curry with paneer cubes", 279, "/images/paneer_butter_masala.jpg"));
        menuList.add(new Dish("Veg Biryani", "Spiced rice with vegetables", 229, "/images/veg_biriyani.jpg"));
        menuList.add(new Dish("Chicken Biryani", "Hyderabadi style chicken biryani", 299, "/images/hyderabadi_biryani.jpg"));
        menuList.add(new Dish("Idli Sambar", "Steamed idli with hot sambar", 99, "/images/idli_sambar.jpg"));
        menuList.add(new Dish("Poori Bhaji", "Fluffy pooris with aloo bhaji", 149, "/images/pooris_aloo_bhaji.jpg"));
        menuList.add(new Dish("Dal Tadka", "Yellow dal tempered with spices", 199, "/images/dal_soup.jpg"));
        menuList.add(new Dish("Palak Paneer", "Paneer in spinach gravy", 249, "/images/palak_paneer.jpg"));
        menuList.add(new Dish("Butter Naan", "Soft naan with butter", 59, "/images/naan_butter.jpg"));
        menuList.add(new Dish("Chole Bhature", "Spicy chickpeas with bhature", 169, "/images/chole_bhature.jpg"));
        menuList.add(new Dish("Samosa", "Crispy samosa with potato filling", 25, "/images/aloo_samosa.jpg"));
        menuList.add(new Dish("Gulab Jamun", "Sweet dessert balls in syrup", 40, "/images/gulab_jamun.jpg"));
        menuList.add(new Dish("Rasgulla", "Soft spongy Bengali sweet", 35, "/images/rasagulla_sweet.jpg"));
        menuList.add(new Dish("Ice Cream", "Vanilla scoop with toppings", 99, "/images/vanilla_scoop.jpg"));
        menuList.add(new Dish("Cold Coffee", "Chilled coffee with cream", 129, "/images/cold_coffee.jpg"));
        menuList.add(new Dish("Lassi", "Sweet Punjabi yogurt drink", 89, "/images/sweet_lassi.jpg"));
    }

    public void refreshMenuItems() {
        dishPanel.removeAll();
        for (Dish d : menuList) {
            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createLineBorder(new Color(78, 52, 46), 2));
            card.setPreferredSize(new Dimension(320, 240));

            try {
                JLabel img = new JLabel(resizeImage(d.getImagePath(), 300, 160));
                img.setHorizontalAlignment(SwingConstants.CENTER);
                card.add(img, BorderLayout.CENTER);
            } catch (Exception e) {
                card.add(new JLabel("[Image missing]"), BorderLayout.CENTER);
            }

            JLabel name = new JLabel("<html><b>" + d.getName() + "</b><br/>" + d.getDescription() + "</html>", SwingConstants.CENTER);
            name.setForeground(Color.decode("#212121"));
            card.add(name, BorderLayout.NORTH);

            JButton addBtn = new JButton("Add ₹" + d.getPrice());
            addBtn.setBackground(new Color(78, 52, 46));
            addBtn.setForeground(Color.WHITE);
            addBtn.setFocusPainted(false);
            addBtn.addActionListener(e -> {
                cart.add(new CartItem(d, 1));
                JOptionPane.showMessageDialog(this, d.getName() + " added to cart");
            });
            card.add(addBtn, BorderLayout.SOUTH);

            dishPanel.add(card);
        }
        dishPanel.revalidate();
        dishPanel.repaint();
    }

    private ImageIcon resizeImage(String path, int width, int height) {
        java.net.URL res = getClass().getResource(path);
        if (res == null) throw new RuntimeException("Image " + path + " not found on classpath");
        ImageIcon icon = new ImageIcon(res);
        Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }
}
