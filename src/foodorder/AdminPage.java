package foodorder;

import foodordering.models.Dish;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AdminPage extends JFrame {
    private JList<String> dishJList;
    public AdminPage() {
        setTitle("Admin - Manage Menu");
        setSize(800, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Color darkTeak = new Color(92, 64, 51);
        Color lightWood = new Color(222, 184, 135);

        JPanel main = new JPanel(new BorderLayout(12,12));
        main.setBackground(lightWood);
        add(main);

        JLabel header = new JLabel("Admin Dashboard - Manage Menu", SwingConstants.CENTER);
        header.setForeground(darkTeak);
        header.setFont(new Font("Arial", Font.BOLD, 18));
        main.add(header, BorderLayout.NORTH);

        // Center: list of dishes
        DefaultListModel<String> model = new DefaultListModel<>();
        for (Dish d : MenuPage.menuList) {
            model.addElement(d.getName() + " - ₹" + d.getPrice());
        }
        dishJList = new JList<>(model);
        dishJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane listScroll = new JScrollPane(dishJList);
        listScroll.setPreferredSize(new Dimension(350, 300));
        main.add(listScroll, BorderLayout.WEST);

        // Right: Add form
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(lightWood);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);

        JLabel nameL = new JLabel("Name:"); nameL.setForeground(darkTeak);
        JLabel descL = new JLabel("Description:"); descL.setForeground(darkTeak);
        JLabel priceL = new JLabel("Price:"); priceL.setForeground(darkTeak);
        JLabel imgL = new JLabel("Image Path (classpath):"); imgL.setForeground(darkTeak);

        JTextField nameF = new JTextField(18);
        JTextField descF = new JTextField(18);
        JTextField priceF = new JTextField(10);
        JTextField imgF = new JTextField(18);
        imgF.setText("/images/placeholder.jpg"); // default

        gbc.gridx=0; gbc.gridy=0; gbc.anchor = GridBagConstraints.LINE_END; form.add(nameL, gbc);
        gbc.gridx=1; gbc.anchor = GridBagConstraints.LINE_START; form.add(nameF, gbc);

        gbc.gridx=0; gbc.gridy=1; gbc.anchor = GridBagConstraints.LINE_END; form.add(descL, gbc);
        gbc.gridx=1; gbc.anchor = GridBagConstraints.LINE_START; form.add(descF, gbc);

        gbc.gridx=0; gbc.gridy=2; gbc.anchor = GridBagConstraints.LINE_END; form.add(priceL, gbc);
        gbc.gridx=1; gbc.anchor = GridBagConstraints.LINE_START; form.add(priceF, gbc);

        gbc.gridx=0; gbc.gridy=3; gbc.anchor = GridBagConstraints.LINE_END; form.add(imgL, gbc);
        gbc.gridx=1; gbc.anchor = GridBagConstraints.LINE_START; form.add(imgF, gbc);

        JButton addBtn = new JButton("Add Dish");
        addBtn.setBackground(darkTeak); addBtn.setForeground(Color.WHITE); addBtn.setFocusPainted(false);
        gbc.gridx=0; gbc.gridy=4; gbc.gridwidth=2; gbc.anchor = GridBagConstraints.CENTER; form.add(addBtn, gbc);

        JButton removeBtn = new JButton("Remove Selected");
        removeBtn.setBackground(darkTeak); removeBtn.setForeground(Color.WHITE); removeBtn.setFocusPainted(false);
        gbc.gridy=5; form.add(removeBtn, gbc);

        main.add(form, BorderLayout.CENTER);

        // Add action listeners
        addBtn.addActionListener(e -> {
            String name = nameF.getText().trim();
            String desc = descF.getText().trim();
            String priceS = priceF.getText().trim();
            String img = imgF.getText().trim();
            if (name.isEmpty() || priceS.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter at least name and price.");
                return;
            }
            double price;
            try { price = Double.parseDouble(priceS); }
            catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Invalid price."); return; }

            Dish d = new Dish(name, desc, price, img);
            MenuPage.menuList.add(d);
            model.addElement(d.getName() + " - ₹" + d.getPrice());
            JOptionPane.showMessageDialog(this, "Dish added.");
            // Also update open MenuPage(s) if any
            // We try to find active MenuPage frames and refresh them
            for (Frame f : Frame.getFrames()) {
                if (f instanceof MenuPage) ((MenuPage) f).refreshMenuItems();
            }
        });

        removeBtn.addActionListener(e -> {
            int idx = dishJList.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(this, "Select a dish to remove.");
                return;
            }
            // remove from shared menu
            MenuPage.menuList.remove(idx);
            model.remove(idx);
            JOptionPane.showMessageDialog(this, "Dish removed.");
            for (Frame f : Frame.getFrames()) {
                if (f instanceof MenuPage) ((MenuPage) f).refreshMenuItems();
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}

