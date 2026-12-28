package ecommerce;

import javax.swing.*;
import java.awt.*;

public class EcommerceGUI extends JFrame {
    private final JTextField nameField;
    private final JTextField priceField;
    private final JComboBox<String> typeBox;
    private final JTextArea outputArea;

    public EcommerceGUI() {
        setTitle("E-Commerce Product Management System");
        setSize(520, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        JLabel nameLabel = new JLabel("Product Name:");
        nameField = new JTextField();

        JLabel priceLabel = new JLabel("Price (RM):");
        priceField = new JTextField();

        JLabel typeLabel = new JLabel("Product Type:");
        typeBox = new JComboBox<>(new String[]{"Electronic", "Apparel"});

        JButton calculateButton = new JButton("Calculate Shipping");
        JButton clearButton = new JButton("Clear");

        outputArea = new JTextArea(9, 30);
        outputArea.setEditable(false);

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(priceLabel);
        panel.add(priceField);
        panel.add(typeLabel);
        panel.add(typeBox);
        panel.add(calculateButton);
        panel.add(clearButton);

        calculateButton.addActionListener(e -> calculateProduct());

        clearButton.addActionListener(e -> {
            nameField.setText("");
            priceField.setText("");
            outputArea.setText("");
            typeBox.setSelectedIndex(0);
        });

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
    }

    private void calculateProduct() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a product name.");
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceField.getText().trim());
            if (price <= 0) {
                JOptionPane.showMessageDialog(this, "Price must be above zero.");
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid price.");
            return;
        }

        // Polymorphic parent-class reference
        Ecommerce selectedProduct;
        if ("Electronic".equals(typeBox.getSelectedItem())) {
           selectedProduct = new ElectronicsProduct(
        900, name, price, 1.0, false,
        "Demo Brand", 12, false
);
        } else {
            selectedProduct = new ApparelProduct(
                    901, name, price, 0.5, false, true,
                    "M", "Cotton", false
            );
        }

        double shipping = selectedProduct.calculateShippingFee();
        outputArea.setText(
                "Product Name: " + name
                + "\nSelected Type: " + typeBox.getSelectedItem()
                + "\nEntered Price: RM" + String.format("%.2f", price)
                + "\nShipping Fee: RM" + String.format("%.2f", shipping)
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EcommerceGUI().setVisible(true));
    }
}