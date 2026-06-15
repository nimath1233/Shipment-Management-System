package Gui;

import Service.DriverService;
import model.Driver;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DriverManagementGUI extends JFrame {
    private DriverService driverService = new DriverService();
    private JTable driverTable;
    private DefaultTableModel tableModel;

    public DriverManagementGUI() {
        setTitle("Driver Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        loadDrivers();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Table setup
        String[] columnNames = {"ID", "Name", "Phone", "Email", "Available", "Shipment ID"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Table is read-only
            }
        };
        driverTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(driverTable);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addButton = new JButton("Add Driver");
        JButton updateButton = new JButton("Update Driver");
        JButton deleteButton = new JButton("Delete Driver");
        JButton assignButton = new JButton("Assign Shipment");
        JButton unassignButton = new JButton("Unassign Shipment");
        JButton refreshButton = new JButton("Refresh");
        JButton backButton = new JButton("Back");  // Back button added

        addButton.addActionListener(e -> showAddDialog());
        updateButton.addActionListener(e -> showUpdateDialog());
        deleteButton.addActionListener(e -> deleteDriver());
        assignButton.addActionListener(e -> showAssignDialog());
        unassignButton.addActionListener(e -> unassignShipment());
        refreshButton.addActionListener(e -> loadDrivers());

        backButton.addActionListener(e -> {
            this.dispose();
            // Optionally open previous window here, e.g.:
            // new MainMenuGUI().setVisible(true);
        });

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(assignButton);
        buttonPanel.add(unassignButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(backButton);

        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadDrivers() {
        tableModel.setRowCount(0);
        List<Driver> drivers = driverService.getAllDrivers();

        for (Driver d : drivers) {
            tableModel.addRow(new Object[]{
                    d.getId(),
                    d.getName(),
                    d.getPhone(),
                    d.getEmail(),
                    d.isAvailable(),
                    d.getShipmentId() != null ? d.getShipmentId() : ""
            });
        }
    }

    private void showAddDialog() {
        JDialog addDialog = new JDialog(this, "Add New Driver", true);
        addDialog.setSize(400, 300);
        addDialog.setLayout(new GridLayout(0, 2, 10, 10));
        addDialog.setLocationRelativeTo(this);

        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emailField = new JTextField();
        JCheckBox availableCheck = new JCheckBox();

        addDialog.add(new JLabel("Name:"));
        addDialog.add(nameField);

        addDialog.add(new JLabel("Phone:"));
        addDialog.add(phoneField);

        addDialog.add(new JLabel("Email:"));
        addDialog.add(emailField);

        addDialog.add(new JLabel("Available:"));
        addDialog.add(availableCheck);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            boolean available = availableCheck.isSelected();

            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(addDialog, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Driver newDriver = new Driver();
            newDriver.setName(name);
            newDriver.setPhone(phone);
            newDriver.setEmail(email);
            newDriver.setAvailable(available);
            newDriver.setShipmentId(null);

            if (driverService.addDriver(newDriver)) {
                JOptionPane.showMessageDialog(addDialog, "Driver added successfully!");
                loadDrivers();
                addDialog.dispose();
            } else {
                JOptionPane.showMessageDialog(addDialog, "Failed to add driver", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        addDialog.add(new JLabel());
        addDialog.add(saveButton);

        addDialog.setVisible(true);
    }

    private void showUpdateDialog() {
        int selectedRow = driverTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a driver to update", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int driverId = (int) tableModel.getValueAt(selectedRow, 0);

        JDialog updateDialog = new JDialog(this, "Update Driver", true);
        updateDialog.setSize(400, 300);
        updateDialog.setLayout(new GridLayout(0, 2, 10, 10));
        updateDialog.setLocationRelativeTo(this);

        JTextField nameField = new JTextField((String) tableModel.getValueAt(selectedRow, 1));
        JTextField phoneField = new JTextField((String) tableModel.getValueAt(selectedRow, 2));
        JTextField emailField = new JTextField((String) tableModel.getValueAt(selectedRow, 3));
        JCheckBox availableCheck = new JCheckBox();
        availableCheck.setSelected((Boolean) tableModel.getValueAt(selectedRow, 4));

        updateDialog.add(new JLabel("Name:"));
        updateDialog.add(nameField);

        updateDialog.add(new JLabel("Phone:"));
        updateDialog.add(phoneField);

        updateDialog.add(new JLabel("Email:"));
        updateDialog.add(emailField);

        updateDialog.add(new JLabel("Available:"));
        updateDialog.add(availableCheck);

        JButton updateButton = new JButton("Update");
        updateButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            boolean available = availableCheck.isSelected();

            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(updateDialog, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Driver driver = new Driver();
            driver.setId(driverId);
            driver.setName(name);
            driver.setPhone(phone);
            driver.setEmail(email);
            driver.setAvailable(available);

            // shipmentId stays unchanged on update here
            driver.setShipmentId(null);

            if (driverService.updateDriver(driver)) {
                JOptionPane.showMessageDialog(updateDialog, "Driver updated successfully!");
                loadDrivers();
                updateDialog.dispose();
            } else {
                JOptionPane.showMessageDialog(updateDialog, "Failed to update driver", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        updateDialog.add(new JLabel());
        updateDialog.add(updateButton);

        updateDialog.setVisible(true);
    }

    private void deleteDriver() {
        int selectedRow = driverTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a driver to delete", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int driverId = (int) tableModel.getValueAt(selectedRow, 0);
        String name = (String) tableModel.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete driver '" + name + "'?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (driverService.deleteDriver(driverId)) {
                JOptionPane.showMessageDialog(this, "Driver deleted successfully!");
                loadDrivers();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete driver", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showAssignDialog() {
        int selectedRow = driverTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a driver to assign shipment", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int driverId = (int) tableModel.getValueAt(selectedRow, 0);

        String shipmentIdStr = JOptionPane.showInputDialog(this, "Enter Shipment ID to assign:");
        if (shipmentIdStr == null || shipmentIdStr.trim().isEmpty()) {
            return; // Cancelled
        }

        int shipmentId;
        try {
            shipmentId = Integer.parseInt(shipmentIdStr.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid shipment ID", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (driverService.assignShipment(driverId, shipmentId)) {
            JOptionPane.showMessageDialog(this, "Shipment assigned successfully!");
            loadDrivers();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to assign shipment", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void unassignShipment() {
        int selectedRow = driverTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a driver to unassign shipment", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int driverId = (int) tableModel.getValueAt(selectedRow, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to unassign shipment from this driver?",
                "Confirm Unassign",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (driverService.unassignShipment(driverId)) {
                JOptionPane.showMessageDialog(this, "Shipment unassigned successfully!");
                loadDrivers();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to unassign shipment", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DriverManagementGUI().setVisible(true);
        });
    }
}
