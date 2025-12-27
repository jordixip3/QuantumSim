package com.antigravity.quantum.demos;

import com.antigravity.quantum.core.Gate;
import com.antigravity.quantum.core.QuantumRegister;
import com.antigravity.quantum.ui.VisualizerPanel;
import javax.swing.*;
import java.awt.*;

public class EntanglementDemo extends JPanel {
    private QuantumRegister qReg;
    private VisualizerPanel visualizer;

    public EntanglementDemo() {
        setLayout(new BorderLayout());

        qReg = new QuantumRegister(2); // 2 Qubits
        visualizer = new VisualizerPanel(2);

        add(visualizer, BorderLayout.CENTER);

        JPanel controls = new JPanel();

        JButton btnReset = new JButton("Reset |00>");
        JButton btnBell = new JButton("Create Bell State (H + CNOT)");

        btnReset.addActionListener(e -> {
            qReg.reset();
            updateVis();
        });

        btnBell.addActionListener(e -> {
            qReg.reset(); // Ensure clean start

            // Step 1: H on Qubit 0
            // Tensor: H tensor I (to apply to q0 in 2-qubit system)
            // Or simpler using register util
            qReg.applyGate(Gate.H(), 0);

            // Step 2: CNOT (Control 0, Target 1)
            // Since our logic for applyGate uses Tensor, applying a multi-qubit gate
            // naturally requires us to pass the full matrix or use a CNOT util.
            // Our Gate.CNOT() is 4x4.
            qReg.applyMatrix(Gate.CNOT());

            updateVis();
        });

        controls.add(btnReset);
        controls.add(btnBell);

        add(controls, BorderLayout.SOUTH);

        JTextArea info = new JTextArea(
                "Entanglement (Bell State) Demo:\n1. Apply H to Q0 -> Superposition.\n2. Apply CNOT (Q0 -> Q1). If Q0 is 1, flip Q1.\nResult: 50% |00> and 50% |11>. No mixed states!");
        info.setEditable(false);
        info.setBackground(new Color(30, 30, 30));
        info.setForeground(Color.LIGHT_GRAY);
        add(info, BorderLayout.NORTH);
    }

    private void updateVis() {
        visualizer.updateState(qReg.getProbabilities());
    }
}
