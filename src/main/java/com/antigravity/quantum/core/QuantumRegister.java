package com.antigravity.quantum.core;

import com.antigravity.quantum.math.Complex;
import com.antigravity.quantum.math.Matrix;
import java.util.Arrays;

public class QuantumRegister {
    private int numQubits;
    private Complex[] stateVector; // Size 2^n

    public QuantumRegister(int numQubits) {
        this.numQubits = numQubits;
        int states = 1 << numQubits;
        stateVector = new Complex[states];

        // Initialize to |0...0>
        stateVector[0] = Complex.ONE;
        for (int i = 1; i < states; i++)
            stateVector[i] = Complex.ZERO;
    }

    // Apply single qubit gate to target qubit index (0 to n-1)
    public void applyGate(Matrix gate, int targetQubit) {
        Matrix fullOp = null;

        // Construct full operator matrix via tensor product
        // Note: Qubits are usually ordered (qn-1 ... q0) or (q0 ... qn-1).
        // We stick to standard tensor product ordering: Qubit 0 is top-most (left in
        // tensor chain).

        for (int i = 0; i < numQubits; i++) {
            Matrix current;
            if (i == targetQubit) {
                current = gate;
            } else {
                current = Gate.I();
            }

            if (fullOp == null)
                fullOp = current;
            else
                fullOp = fullOp.tensor(current);
        }

        stateVector = fullOp.multiply(stateVector);
    }

    // Apply CNOT for adjacent qubits or specific logic?
    // For simplicity in this demo, we assume specialized calls or construction for
    // multi-qubit gates.
    // If using the standard CNOT() it is strictly a 2-Qubit matrix.
    // To apply CNOT on arbitrary qubits in an N-qubit system is complex (Swap gates
    // etc).
    // FOR DEMO: We will allow applying an arbitrary Matrix directly if it matches
    // system size.

    public void applyMatrix(Matrix fullGate) {
        if (fullGate.size != stateVector.length) {
            System.err.println("Gate size mismatch! Expected " + stateVector.length + " got " + fullGate.size);
            return;
        }
        stateVector = fullGate.multiply(stateVector);
    }

    public Complex[] getStateVector() {
        return stateVector;
    }

    public double[] getProbabilities() {
        double[] probs = new double[stateVector.length];
        for (int i = 0; i < stateVector.length; i++) {
            probs[i] = stateVector[i].absSq();
        }
        return probs;
    }

    public int getNumQubits() {
        return numQubits;
    }

    public void reset() {
        int states = 1 << numQubits;
        stateVector[0] = Complex.ONE;
        for (int i = 1; i < states; i++)
            stateVector[i] = Complex.ZERO;
    }
}
