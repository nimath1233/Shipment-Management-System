package Gui;

import Service.DeliveryService;
import model.DeliveryPersonnel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DeliveryPersonnelGUI extends JFrame {

    private DeliveryService deliveryService = new DeliveryService();

    private JLabel lblId;
    private JTextField txtId;
    private JLabel lblName;
    private JTextField txtName;
    private JLabel lblEmail;
    private JTextField txtEmail;
    private JLabel lblPhone;
    private JTextField txtPhone;
    private JLabel lblAssignedRoute;
    private JTextField txtAssignedRoute;
    private JLabel lblAvailabilityStatus;
    private JTextField txtAvailabilityStatus;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    private JButton btnBack;

    private JTable tblPersonnel;
    private DefaultTableModel tableModel;

    public DeliveryPersonnelGUI() {
        setTitle("Delivery Personnel Management");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        loadPersonnel();
    }

    private void initComponents() {
        // Labels and TextFields
        lblId = new JLabel("Personnel ID:");
        txtId = new JTextField();
        txtId.setEditable(false);

        lblName = new JLabel("Name:");
        txtName = new JTextField();

        lblEmail = new JLabel("Email:");
        txtEmail = new JTextField();

        lblPhone = new JLabel("Phone:");
        txtPhone = new JTextField();

        lblAssignedRoute = new JLabel("Assigned Route:");
        txtAssignedRoute = new JTextField();

        lblAvailabilityStatus = new JLabel("Availability Status:");
        txtAvailabilityStatus = new JTextField();

        // Buttons
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");
        btnBack = new JButton("Back");

        // Table
        String[] columns = {"ID", "Name", "Email", "Phone", "Assigned Route", "Availability Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tblPersonnel = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tblPersonnel);

        // Layout for input fields (left panel)
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(lblId);
        inputPanel.add(txtId);
        inputPanel.add(lblName);
        inputPanel.add(txtName);
        inputPanel.add(lblEmail);
        inputPanel.add(txtEmail);
        inputPanel.add(lblPhone);
        inputPanel.add(txtPhone);
        inputPanel.add(lblAssignedRoute);
        inputPanel.add(txtAssignedRoute);
        inputPanel.add(lblAvailabilityStatus);
        inputPanel.add(txtAvailabilityStatus);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnBack);

        // Main layout
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout(10, 10));
        cp.add(inputPanel, BorderLayout.NORTH);
        cp.add(scrollPane, BorderLayout.CENTER);
        cp.add(buttonPanel, BorderLayout.SOUTH);

        // Button listeners
        btnAdd.addActionListener(e -> addPersonnel());
        btnUpdate.addActionListener(e -> updatePersonnel());
        btnDelete.addActionListener(e -> deletePersonnel());
        btnClear.addActionListener(e -> clearInputs());
        btnBack.addActionListener(e -> {
            dispose();
            // Optionally open previous window here
        });

        // Table row click loads selected row data into inputs
        tblPersonnel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tblPersonnel.getSelectedRow() != -1) {
                loadSelectedPersonnelToInputs();
            }
        });
    }

    private void loadPersonnel() {
        tableModel.setRowCount(0);
        List<DeliveryPersonnel> personnelList = deliveryService.getAllPersonnel();
        for (DeliveryPersonnel p : personnelList) {
            Object[] row = {
                    p.getId(),
                    p.getName(),
                    p.getEmail(),
                    p.getPhone(),
                    p.getAssignedRoute(),
                    p.getAvailabilityStatus()
            };
            tableModel.addRow(row);
        }
    }

    private void loadSelectedPersonnelToInputs() {
        int selectedRow = tblPersonnel.getSelectedRow();
        if (selectedRow >= 0) {
            txtId.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtName.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtEmail.setText(tableModel.getValueAt(selectedRow, 2).toString());
            txtPhone.setText(tableModel.getValueAt(selectedRow, 3).toString());
            txtAssignedRoute.setText(tableModel.getValueAt(selectedRow, 4).toString());
            txtAvailabilityStatus.setText(tableModel.getValueAt(selectedRow, 5).toString());
        }
    }

    private void clearInputs() {
        txtId.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        txtAssignedRoute.setText("");
        txtAvailabilityStatus.setText("");
        tblPersonnel.clearSelection();
    }

    private void addPersonnel() {
        try {
            DeliveryPersonnel p = new DeliveryPersonnel();
            p.setName(txtName.getText().trim());
            p.setEmail(txtEmail.getText().trim());
            p.setPhone(txtPhone.getText().trim());
            p.setAssignedRoute(txtAssignedRoute.getText().trim());
            p.setAvailabilityStatus(txtAvailabilityStatus.getText().trim());

            boolean success = deliveryService.addPersonnel(p);
            if (success) {
                JOptionPane.showMessageDialog(this, "Personnel added successfully.");
                loadPersonnel();
                clearInputs();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add personnel.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input data.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updatePersonnel() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            DeliveryPersonnel p = new DeliveryPersonnel();
            p.setId(id);
            p.setName(txtName.getText().trim());
            p.setEmail(txtEmail.getText().trim());
            p.setPhone(txtPhone.getText().trim());
            p.setAssignedRoute(txtAssignedRoute.getText().trim());
            p.setAvailabilityStatus(txtAvailabilityStatus.getText().trim());

            boolean success = deliveryService.updatePersonnel(p);
            if (success) {
                JOptionPane.showMessageDialog(this, "Personnel updated successfully.");
                loadPersonnel();
                clearInputs();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update personnel.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Select a valid personnel to update.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deletePersonnel() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure to delete this personnel?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = deliveryService.deletePersonnel(id);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Personnel deleted successfully.");
                    loadPersonnel();
                    clearInputs();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete personnel.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Select a valid personnel to delete.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DeliveryPersonnelGUI().setVisible(true);
        });
    }
}
