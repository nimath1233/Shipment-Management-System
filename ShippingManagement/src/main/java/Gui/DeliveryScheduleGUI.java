package Gui;

import Service.DeliveryScheduleService;
import model.DeliverySchedule;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

public class DeliveryScheduleGUI extends JFrame {

    private DeliveryScheduleService scheduleService = new DeliveryScheduleService();
    private JTable scheduleTable;
    private DefaultTableModel tableModel;

    public DeliveryScheduleGUI() {
        setTitle("Delivery Schedule Management");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        loadSchedules();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columnNames = {
                "ID", "Customer Name", "Contact Number", "Address",
                "Preferred Date", "Preferred Time Slot", "Delivery Status"
        };
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;  // Non-editable table cells
            }
        };

        scheduleTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(scheduleTable);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton addButton = new JButton("Add Schedule");
        JButton updateButton = new JButton("Update Status");
        JButton deleteButton = new JButton("Delete Schedule");
        JButton refreshButton = new JButton("Refresh");
        JButton backButton = new JButton("Back");

        addButton.addActionListener(e -> showAddDialog());
        updateButton.addActionListener(e -> showUpdateDialog());
        deleteButton.addActionListener(e -> deleteSchedule());
        refreshButton.addActionListener(e -> loadSchedules());

        backButton.addActionListener(e -> {
            dispose(); // close current window
        });

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(backButton);

        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadSchedules() {
        tableModel.setRowCount(0);
        List<DeliverySchedule> schedules = scheduleService.getAllSchedules();

        for (DeliverySchedule schedule : schedules) {
            Object[] rowData = {
                    schedule.getScheduleId(),
                    schedule.getCustomerName(),
                    schedule.getContactNumber(),
                    schedule.getAddress(),
                    schedule.getPreferredDate(),
                    schedule.getPreferredTimeSlot(),
                    schedule.getDeliveryStatus()
            };
            tableModel.addRow(rowData);
        }
    }

    private void showAddDialog() {
        JDialog addDialog = new JDialog(this, "Add New Delivery Schedule", true);
        addDialog.setSize(450, 350);
        addDialog.setLocationRelativeTo(this);
        addDialog.setLayout(new GridLayout(0, 2, 10, 10));

        JTextField nameField = new JTextField();
        JTextField contactField = new JTextField();
        JTextArea addressArea = new JTextArea(3, 20);
        JTextField dateField = new JTextField();  // Format: yyyy-MM-dd
        JTextField timeSlotField = new JTextField();
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"Scheduled", "In Transit", "Delivered", "Cancelled"});

        addDialog.add(new JLabel("Customer Name:"));
        addDialog.add(nameField);
        addDialog.add(new JLabel("Contact Number:"));
        addDialog.add(contactField);
        addDialog.add(new JLabel("Address:"));
        addDialog.add(new JScrollPane(addressArea));
        addDialog.add(new JLabel("Preferred Date (yyyy-MM-dd):"));
        addDialog.add(dateField);
        addDialog.add(new JLabel("Preferred Time Slot:"));
        addDialog.add(timeSlotField);
        addDialog.add(new JLabel("Delivery Status:"));
        addDialog.add(statusCombo);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            try {
                DeliverySchedule schedule = new DeliverySchedule();
                schedule.setCustomerName(nameField.getText().trim());
                schedule.setContactNumber(contactField.getText().trim());
                schedule.setAddress(addressArea.getText().trim());

                // Convert string to java.sql.Date
                String dateText = dateField.getText().trim();
                if (dateText.isEmpty()) {
                    throw new IllegalArgumentException("Date cannot be empty");
                }
                java.util.Date utilDate = new SimpleDateFormat("yyyy-MM-dd").parse(dateText);
                schedule.setPreferredDate(new Date(utilDate.getTime()));

                schedule.setPreferredTimeSlot(timeSlotField.getText().trim());
                schedule.setDeliveryStatus((String) statusCombo.getSelectedItem());

                if (scheduleService.addSchedule(schedule)) {
                    JOptionPane.showMessageDialog(addDialog, "Schedule added successfully!");
                    loadSchedules();
                    addDialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(addDialog, "Failed to add schedule", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(addDialog, "Invalid date format. Use yyyy-MM-dd.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(addDialog, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        addDialog.add(new JLabel()); // empty cell
        addDialog.add(saveButton);

        addDialog.setVisible(true);
    }

    private void showUpdateDialog() {
        int selectedRow = scheduleTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a schedule to update", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int scheduleId = (int) tableModel.getValueAt(selectedRow, 0);
        String currentStatus = (String) tableModel.getValueAt(selectedRow, 6);

        JDialog updateDialog = new JDialog(this, "Update Delivery Status", true);
        updateDialog.setSize(300, 150);
        updateDialog.setLocationRelativeTo(this);
        updateDialog.setLayout(new FlowLayout());

        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"Scheduled", "In Transit", "Delivered", "Cancelled"});
        statusCombo.setSelectedItem(currentStatus);

        JButton updateButton = new JButton("Update");
        updateButton.addActionListener(e -> {
            String newStatus = (String) statusCombo.getSelectedItem();

            if (scheduleService.updateStatus(scheduleId, newStatus)) {
                JOptionPane.showMessageDialog(updateDialog, "Status updated successfully!");
                loadSchedules();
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

    private void deleteSchedule() {
        int selectedRow = scheduleTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a schedule to delete", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int scheduleId = (int) tableModel.getValueAt(selectedRow, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this schedule?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (scheduleService.deleteSchedule(scheduleId)) {
                JOptionPane.showMessageDialog(this, "Schedule deleted successfully!");
                loadSchedules();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete schedule", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DeliveryScheduleGUI gui = new DeliveryScheduleGUI();
            gui.setVisible(true);
        });
    }
}
