package Gui;

import Dao.ShipmentDAO;
import model.Shipment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;

public class TrackShipmentGUI extends JFrame {

    private JTextField shipmentIdField;
    private JButton searchButton;
    private JButton backButton; // Back button
    private JTextArea resultArea;

    private ShipmentDAO shipmentDAO;

    public TrackShipmentGUI() {
        shipmentDAO = new ShipmentDAO();

        setTitle("Track Shipment");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Top panel for input
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Enter Shipment ID:"));

        shipmentIdField = new JTextField(10);
        inputPanel.add(shipmentIdField);

        searchButton = new JButton("Search");
        inputPanel.add(searchButton);

        backButton = new JButton("Back");
        inputPanel.add(backButton);  // Add back button next to search

        add(inputPanel, BorderLayout.NORTH);

        // Text area for showing results
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        // Button click events
        searchButton.addActionListener(e -> searchShipment());

        backButton.addActionListener(e -> this.dispose());  // Close window on back
    }

    private void searchShipment() {
        String input = shipmentIdField.getText().trim();
        if (input.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a shipment ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int shipmentId;
        try {
            shipmentId = Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid shipment ID format. Please enter a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Shipment shipment = shipmentDAO.getShipmentById(shipmentId);

        if (shipment != null) {
            displayShipmentDetails(shipment);
        } else {
            resultArea.setText("Shipment with ID " + shipmentId + " not found.");
        }
    }

    private void displayShipmentDetails(Shipment shipment) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        StringBuilder sb = new StringBuilder();
        sb.append("Shipment ID: ").append(shipment.getId()).append("\n");
        sb.append("Customer Name: ").append(shipment.getCustomerName()).append("\n");
        sb.append("Customer Email: ").append(shipment.getCustomerEmail()).append("\n");
        sb.append("Tracking Number: ").append(shipment.getTrackingNumber()).append("\n");
        sb.append("Package Description: ").append(shipment.getPackageDescription()).append("\n");
        sb.append("Status: ").append(shipment.getStatus()).append("\n");
        sb.append("Shipping Date: ").append(shipment.getShippingDate() != null ? sdf.format(shipment.getShippingDate()) : "N/A").append("\n");

        resultArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TrackShipmentGUI().setVisible(true);
        });
    }
}
