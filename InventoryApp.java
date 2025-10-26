package InventorySystem.frontend.backend;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

// Combined backend + frontend
public class InventoryApp {

    // ===== Backend Logic =====
    static class InventoryItem {
        private String id;
        private String name;
        private int quantity;
        private double price;

        public InventoryItem(String id, String name, int quantity, double price) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public int getQuantity() { return quantity; }
        public double getPrice() { return price; }

        public void setName(String name) { this.name = name; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public void setPrice(double price) { this.price = price; }

        @Override
        public String toString() {
            return id + " | " + name + " | Qty: " + quantity + " | $" + price;
        }
    }

    static class InventoryManager {
        private List<InventoryItem> items;

        public InventoryManager() {
            items = new ArrayList<>();
        }

        public void addItem(InventoryItem item) {
            items.add(item);
        }

        public boolean updateItem(String id, String name, int quantity, double price) {
            for (InventoryItem item : items) {
                if (item.getId().equals(id)) {
                    item.setName(name);
                    item.setQuantity(quantity);
                    item.setPrice(price);
                    return true;
                }
            }
            return false;
        }

        public boolean deleteItem(String id) {
            return items.removeIf(item -> item.getId().equals(id));
        }

        public List<InventoryItem> getItems() {
            return items;
        }
    }

    // ===== Frontend GUI =====
    private JFrame frame;
    private JTextField idField, nameField, quantityField, priceField;
    private JTextArea inventoryArea;
    private InventoryManager manager;

    public InventoryApp() {
        manager = new InventoryManager();
        frame = new JFrame("Inventory Management System");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.add(new JLabel("ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        inputPanel.add(quantityField);

        inputPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        inputPanel.add(priceField);

        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");

        inputPanel.add(addButton);
        inputPanel.add(updateButton);
        inputPanel.add(deleteButton);

        frame.add(inputPanel, BorderLayout.NORTH);

        // Inventory Display
        inventoryArea = new JTextArea();
        inventoryArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(inventoryArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        // Button Actions
        addButton.addActionListener(e -> addItem());
        updateButton.addActionListener(e -> updateItem());
        deleteButton.addActionListener(e -> deleteItem());

        frame.setVisible(true);
    }

    private void addItem() {
        String id = idField.getText();
        String name = nameField.getText();
        int quantity;
        double price;
        try {
            quantity = Integer.parseInt(quantityField.getText());
            price = Double.parseDouble(priceField.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Enter valid quantity and price");
            return;
        }
        InventoryItem item = new InventoryItem(id, name, quantity, price);
        manager.addItem(item);
        refreshInventory();
        clearFields();
    }

    private void updateItem() {
        String id = idField.getText();
        String name = nameField.getText();
        int quantity;
        double price;
        try {
            quantity = Integer.parseInt(quantityField.getText());
            price = Double.parseDouble(priceField.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Enter valid quantity and price");
            return;
        }
        if (manager.updateItem(id, name, quantity, price)) {
            JOptionPane.showMessageDialog(frame, "Item updated successfully");
        } else {
            JOptionPane.showMessageDialog(frame, "Item not found");
        }
        refreshInventory();
        clearFields();
    }

    private void deleteItem() {
        String id = idField.getText();
        if (manager.deleteItem(id)) {
            JOptionPane.showMessageDialog(frame, "Item deleted successfully");
        } else {
            JOptionPane.showMessageDialog(frame, "Item not found");
        }
        refreshInventory();
        clearFields();
    }

    private void refreshInventory() {
        inventoryArea.setText("");
        for (InventoryItem item : manager.getItems()) {
            inventoryArea.append(item.toString() + "\n");
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        quantityField.setText("");
        priceField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(InventoryApp::new);
    }
}
