    package com.sliit.shippingmanagement;

import Gui.MainDashboard;
import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.Color;
import java.awt.Dimension;

/**
 *
 * @author ASUS
 */
public class ShippingManagement {

    public static void main(String[] args) {
        FlatDarkLaf.setup();

        // 1. Modern rounded corners
        UIManager.put("Button.arc", 16);
        UIManager.put("Component.arc", 12);
        UIManager.put("TextComponent.arc", 12);

        // 2. Custom Indigo Accent Color (#6366F1)
        Color accentColor = new Color(99, 102, 241);
        UIManager.put("Component.focusColor", accentColor);
        UIManager.put("Button.focusedBorderColor", accentColor);
        UIManager.put("ScrollBar.thumbHoverColor", accentColor);

        // 3. Spacious, clean tables
        UIManager.put("Table.rowHeight", 30);
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.showVerticalLines", false);
        UIManager.put("Table.intercellSpacing", new Dimension(0, 1));

        SwingUtilities.invokeLater(() -> {
            new MainDashboard().setVisible(true);
        });
    }
}
