package Gui;

import Service.ShipmentService;
import model.Shipment;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ShipmentGUI extends JFrame {
    private ShipmentService shipmentService = new ShipmentService();
    private JTable shipmentTable;
    private DefaultTableModel tableModel;

    public ShipmentGUI() {
        setTitle("Shipment Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        loadShipments();
    }

    private void initComponents() {
        // Main panel with border layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Table setup
        String[] columnNames = {"ID", "Customer Name", "Email", "Tracking #", "Description", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table non-editable
            }
        };
        shipmentTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(shipmentTable);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addButton = new JButton("Add Shipment");
        JButton updateButton = new JButton("Update Status");
        JButton deleteButton = new JButton("Delete Shipment");
        JButton refreshButton = new JButton("Refresh");
        JButton backButton = new JButton("Back"); // Back button

        // Add action listeners
        addButton.addActionListener(e -> showAddDialog());
        updateButton.addActionListener(e -> showUpdateDialog());
        deleteButton.addActionListener(e -> deleteShipment());
        refreshButton.addActionListener(e -> loadShipments());
        backButton.addActionListener(e -> this.dispose()); // Close current window

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(backButton); // Add Back button to panel

        // Add components to main panel
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadShipments() {
        tableModel.setRowCount(0); // Clear existing data
        List<Shipment> shipments = shipmentService.getAllShipments();

        for (Shipment shipment : shipments) {
            Object[] rowData = {
                    shipment.getId(),
                    shipment.getCustomerName(),
                    shipment.getCustomerEmail(),
                    shipment.getTrackingNumber(),
                    shipment.getPackageDescription(),
                    shipment.getStatus()
            };
            tableModel.addRow(rowData);
        }
    }

    private void showAddDialog() {
        JDialog addDialog = new JDialog(this, "Add New Shipment", true);
        addDialog.setSize(400, 300);
        addDialog.setLayout(new GridLayout(0, 2, 10, 10));
        addDialog.setLocationRelativeTo(this);

        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField trackingField = new JTextField();
        JTextArea descArea = new JTextArea(3, 20);
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"Pending", "Shipped", "Delivered", "Cancelled"});

        addDialog.add(new JLabel("Customer Name:"));
        addDialog.add(nameField);
        addDialog.add(new JLabel("Customer Email:"));
        addDialog.add(emailField);
        addDialog.add(new JLabel("Tracking Number:"));
        addDialog.add(trackingField);
        addDialog.add(new JLabel("Package Description:"));
        addDialog.add(new JScrollPane(descArea));
        addDialog.add(new JLabel("Status:"));
        addDialog.add(statusCombo);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            Shipment newShipment = new Shipment(
                    nameField.getText(),
                    emailField.getText(),
                    trackingField.getText(),
                    descArea.getText(),
                    (String) statusCombo.getSelectedItem(),
                    new java.util.Date()
            );

            if (shipmentService.addShipment(newShipment)) {
                JOptionPane.showMessageDialog(addDialog, "Shipment added successfully!");
                loadShipments();
                addDialog.dispose();
            } else {
                JOptionPane.showMessageDialog(addDialog, "Failed to add shipment", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        addDialog.add(new JLabel()); // Empty cell for layout
        addDialog.add(saveButton);

        addDialog.setVisible(true);
    }

    private void showUpdateDialog() {
        int selectedRow = shipmentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a shipment to update", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int shipmentId = (int) tableModel.getValueAt(selectedRow, 0);
        String currentStatus = (String) tableModel.getValueAt(selectedRow, 5);

        JDialog updateDialog = new JDialog(this, "Update Shipment Status", true);
        updateDialog.setSize(300, 150);
        updateDialog.setLayout(new FlowLayout());
        updateDialog.setLocationRelativeTo(this);

        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"Pending", "Shipped", "Delivered", "Cancelled"});
        statusCombo.setSelectedItem(currentStatus);

        JButton updateButton = new JButton("Update");
        updateButton.addActionListener(e -> {
            String newStatus = (String) statusCombo.getSelectedItem();

            Shipment shipment = new Shipment();
            shipment.setId(shipmentId);
            shipment.setStatus(newStatus);

            if (shipmentService.updateShipment(shipment)) {
                JOptionPane.showMessageDialog(updateDialog, "Status updated successfully!");
                loadShipments();
                updateDialog.dispose();
            } else {
                JOptionPane.showMessageDialog(updateDialog, "Failed to update status", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        updateDialog.add(new JLabel("New Status:"));
        updateDialog.add(statusCombo);
        updateDialog.add(updateButton);

        updateDialog.setVisible(true);
    }

    private void deleteShipment() {
        int selectedRow = shipmentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a shipment to delete", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int shipmentId = (int) tableModel.getValueAt(selectedRow, 0);
        String trackingNumber = (String) tableModel.getValueAt(selectedRow, 3);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete shipment #" + trackingNumber + "?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (shipmentService.deleteShipment(shipmentId)) {
                JOptionPane.showMessageDialog(this, "Shipment deleted successfully!");
                loadShipments();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete shipment", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ShipmentGUI gui = new ShipmentGUI();
            gui.setVisible(true);
        });
    }
}
