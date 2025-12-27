package com.antigravity.quantum.demos;

import com.antigravity.quantum.core.Gate;
import com.antigravity.quantum.core.QuantumRegister;
import com.antigravity.quantum.ui.VisualizerPanel;
import javax.swing.*;
import java.awt.*;

public class SuperpositionDemo extends JPanel {
    private QuantumRegister qReg;
    private VisualizerPanel visualizer;

    public SuperpositionDemo() {
        setLayout(new BorderLayout());

        qReg = new QuantumRegister(1); // 1 Qubit
        visualizer = new VisualizerPanel(1);

        add(visualizer, BorderLayout.CENTER);

        JPanel controls = new JPanel();

        JButton btnReset = new JButton("Reset |0>");
        JButton btnH = new JButton("Apply Hadamard (H)");
        JButton btnX = new JButton("Apply Pauli-X (NOT)");
        JButton btnMeasure = new JButton("Measure");

        btnReset.addActionListener(e -> {
            qReg.reset();
            updateVis();
        });

        btnH.addActionListener(e -> {
            qReg.applyGate(Gate.H(), 0);
            updateVis();
        });

        btnX.addActionListener(e -> {
            qReg.applyGate(Gate.X(), 0);
            updateVis();
        });

        btnMeasure.addActionListener(e -> {
            Measure();
        });

        controls.add(btnReset);
        controls.add(btnH);
        controls.add(btnX);
        controls.add(btnMeasure);

        add(controls, BorderLayout.SOUTH);

        JTextArea info = new JTextArea(
                "Superposition Demo:\n1. Start at |0>\n2. Apply H to create superposition 50% |0> and 50% |1>\n3. Measurement collapses the state.");
        info.setEditable(false);
        info.setBackground(new Color(30, 30, 30));
        info.setForeground(Color.LIGHT_GRAY);
        add(info, BorderLayout.NORTH);
    }

    private void updateVis() {
        visualizer.updateState(qReg.getProbabilities());
    }

    private void Measure() {
        // Simple mock measurement based on probabilities
        double[] probs = qReg.getProbabilities();
        double r = Math.random();

        // Collapse
        if (r < probs[0]) {
            qReg.reset(); // Force to |0>
            JOptionPane.showMessageDialog(this, "Measured: 0");
        } else {
            qReg.reset();
            qReg.applyGate(Gate.X(), 0); // Force to |1>
            JOptionPane.showMessageDialog(this, "Measured: 1");
        }
        updateVis();
    }
}
