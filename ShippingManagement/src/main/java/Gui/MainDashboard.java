package Gui;

import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {

    public MainDashboard() {
        setTitle("Florophile Shipment Management");
        setSize(480, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        // Main Container Panel
        JPanel containerPanel = new JPanel(new BorderLayout());
        containerPanel.setBackground(new Color(30, 33, 37));

        // 1. Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(new Color(23, 26, 29));
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(48, 54, 61)),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        ));

        JLabel titleLabel = new JLabel("Florophile Logistics");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Shipment & Driver Management Hub");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(139, 148, 158));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        headerPanel.add(subtitleLabel);

        // 2. Buttons Grid Panel
        JPanel buttonsPanel = new JPanel(new GridLayout(6, 1, 0, 12));
        buttonsPanel.setOpaque(false);
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));

        JButton shipmentBtn = new JButton("Shipment Management");
        shipmentBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        shipmentBtn.addActionListener(e -> new ShipmentGUI().setVisible(true));
        buttonsPanel.add(shipmentBtn);

        JButton driverBtn = new JButton("Driver Management");
        driverBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        driverBtn.addActionListener(e -> new DriverManagementGUI().setVisible(true));
        buttonsPanel.add(driverBtn);

        JButton deliveryPersonnelBtn = new JButton("Delivery Personnel");
        deliveryPersonnelBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        deliveryPersonnelBtn.addActionListener(e -> new DeliveryPersonnelGUI().setVisible(true));
        buttonsPanel.add(deliveryPersonnelBtn);

        JButton scheduleBtn = new JButton("Schedule Deliveries");
        scheduleBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        scheduleBtn.addActionListener(e -> new DeliveryScheduleGUI().setVisible(true));
        buttonsPanel.add(scheduleBtn);

        JButton trackBtn = new JButton("Track Shipments");
        trackBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        trackBtn.addActionListener(e -> new TrackShipmentGUI().setVisible(true));
        buttonsPanel.add(trackBtn);

        JButton reportBtn = new JButton("Monthly Reports");
        reportBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        reportBtn.addActionListener(e -> new ReportForm().setVisible(true));
        buttonsPanel.add(reportBtn);

        containerPanel.add(headerPanel, BorderLayout.NORTH);
        containerPanel.add(buttonsPanel, BorderLayout.CENTER);

        add(containerPanel);
    }

    public static void main(String[] args) {
        FlatDarkLaf.setup();
        SwingUtilities.invokeLater(() -> new MainDashboard().setVisible(true));
    }
}
