package com.antigravity.quantum.ui;

import com.formdev.flatlaf.FlatDarkLaf;
import com.antigravity.quantum.demos.EntanglementDemo;
import com.antigravity.quantum.demos.TeleportationDemo;
import com.antigravity.quantum.demos.SuperpositionDemo;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Antigravity Quantum Simulator");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Tabbed View for Demos
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Superposition", new SuperpositionDemo());
        tabbedPane.addTab("Entanglement", new EntanglementDemo());
        tabbedPane.addTab("Teleportation", new TeleportationDemo());

        add(tabbedPane);
    }

    public static void main(String[] args) {
        FlatDarkLaf.setup();
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}
