package Gui;

import Service.ReportService;

import javax.swing.*;
import java.awt.*;

public class ReportForm extends JFrame {

    private JTextArea reportArea;
    private ReportService reportService = new ReportService();

    public ReportForm() {
        setTitle("Shipment & Driver Summary Report");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout());

        JButton generateBtn = new JButton("Generate Summary Report");
        generateBtn.addActionListener(e -> generateReport());

        JButton clearBtn = new JButton("Clear Report");
        clearBtn.addActionListener(e -> reportArea.setText(""));

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> {
            this.dispose();  // Close this window
            // If you want to open another window on back, do it here, e.g.:
            // new MainMenuGUI().setVisible(true);
        });

        JPanel topPanel = new JPanel();
        topPanel.add(generateBtn);
        topPanel.add(clearBtn);
        topPanel.add(backBtn);

        reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(reportArea);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        add(panel);
    }

    private void generateReport() {
        String report = reportService.generateSummaryReport();
        reportArea.setText(report);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ReportForm rf = new ReportForm();
            rf.setVisible(true);
        });
    }
}

