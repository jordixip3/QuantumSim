package com.antigravity.quantum.demos;

import com.antigravity.quantum.core.Gate;
import com.antigravity.quantum.core.QuantumRegister;
import com.antigravity.quantum.math.Complex;
import com.antigravity.quantum.math.Matrix;
import com.antigravity.quantum.ui.VisualizerPanel;
import javax.swing.*;
import java.awt.*;

public class TeleportationDemo extends JPanel {
    private QuantumRegister qReg;
    private VisualizerPanel visualizer;

    // Custom CNOT matrix for Q1->Q2 (Control=1, Target=2) in a 3-qubit system
    // Standard Gate.CNOT is 4x4 (2 qubit). We need 8x8.
    // We construct it manually or composition?
    // To keep it simple: We just re-implement the protocol steps with "Apply Gate
    // to target" logic.
    // BUT our QuantumRegister.applyGate only handles single-qubit gates tensor
    // producted with I.
    // We need a specific CNOT(control_idx, target_idx) generator or manual 8x8
    // matrix.

    // For this demo, we will use a hardcoded 3-qubit sequence.

    public TeleportationDemo() {
        setLayout(new BorderLayout());

        // 3 Qubits:
        // Q0: Alice's Qubit (The one to teleport)
        // Q1: Alice's half of Entangled pair
        // Q2: Bob's half (Destination)
        qReg = new QuantumRegister(3);
        visualizer = new VisualizerPanel(3);

        add(visualizer, BorderLayout.CENTER);

        JPanel controls = new JPanel();
        JButton btnRun = new JButton("Run Protocol");
        JButton btnReset = new JButton("Reset");

        // Initial set Q0 to some 'random' superposition to prove teleportation works
        // Let's set Q0 to H|0> (50/50)
        qReg.applyGate(Gate.H(), 0);
        // Or something unequal like rotate?
        // For visual clarity, let's stick to H for now (so we look for specific
        // pattern).

        updateVis();

        btnReset.addActionListener(e -> {
            qReg.reset();
            // Prep payload again
            qReg.applyGate(Gate.H(), 0);
            updateVis();
        });

        btnRun.addActionListener(e -> {
            // STEP 1: Entangle Q1 and Q2 (Bell Pair)
            // H on Q1
            qReg.applyGate(Gate.H(), 1);
            // CNOT (Q1 -> Q2)
            applyCNOT(1, 2);

            // STEP 2: Alice operations
            // CNOT (Q0 -> Q1)
            applyCNOT(0, 1);
            // H on Q0
            qReg.applyGate(Gate.H(), 0);

            // STEP 3: "Measurement" and Bob's correction
            // In a real generic sim we would measure Q0, Q1 giving 00, 01, 10, 11
            // And apply X/Z on Q2 accordingly.
            // In a pure unitary sim (without collapse), we can simulate the conditional
            // gates
            // as Controlled gates from Q0/Q1 to Q2.

            // CNOT (Q1 -> Q2) aka CX
            applyCNOT(1, 2);

            // CZ (Q0 -> Q2)
            // CZ is H -> CNOT -> H on target
            qReg.applyGate(Gate.H(), 2);
            applyCNOT(0, 2);
            qReg.applyGate(Gate.H(), 2);

            // Result: Q2 should now be in the state Q0 was in initially (Superposition).
            // Q0 and Q1 will be collapsed (or entangled in specific way).

            updateVis();
            JOptionPane.showMessageDialog(this,
                    "Teleportation Complete!\nQubit 2 (Bob) now holds the state Qubit 0 had.");
        });

        controls.add(btnReset);
        controls.add(btnRun);
        add(controls, BorderLayout.SOUTH);

        add(new JLabel(" Teleporting state of Q0 -> Q2"), BorderLayout.NORTH);
    }

    // Helper to generate N-qubit CNOT matrix
    // This is expensive (8x8) but fine for demo.
    private void applyCNOT(int control, int target) {
        // We iterate all 8 states (000 to 111)
        // If 'control' bit is set, flip 'target' bit.
        // Construct the permutation matrix.

        int size = 8;
        Matrix op = new Matrix(size);

        for (int i = 0; i < size; i++) {
            // Check if control bit is set in 'i'
            // Q0 is MSB or LSB?
            // In our loop order (Gate tensor logic): index 0 is MSB usually.
            // Let's assume index 0 = MSB (Leftmost).

            // Qubit 0 mask: 100 (4)
            // Qubit 1 mask: 010 (2)
            // Qubit 2 mask: 001 (1)

            // BUT, our QuantumRegister.applyGate loop puts idx 0 at top...
            // Let's stick to: Q0 is High bit.

            int cMask = 1 << (2 - control);
            int tMask = 1 << (2 - target);

            int dest = i;
            if ((i & cMask) != 0) {
                // Flip target
                dest = i ^ tMask;
            }

            op.set(dest, i, Complex.ONE);
        }

        qReg.applyMatrix(op);
    }

    private void updateVis() {
        visualizer.updateState(qReg.getProbabilities());
    }
}
