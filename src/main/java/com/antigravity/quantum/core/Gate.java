package com.antigravity.quantum.core;

import com.antigravity.quantum.math.Complex;
import com.antigravity.quantum.math.Matrix;

public class Gate {

    // Identity
    public static Matrix I() {
        return new Matrix(new Complex[][] {
                { Complex.ONE, Complex.ZERO },
                { Complex.ZERO, Complex.ONE }
        });
    }

    // Pauli-X (NOT)
    public static Matrix X() {
        return new Matrix(new Complex[][] {
                { Complex.ZERO, Complex.ONE },
                { Complex.ONE, Complex.ZERO }
        });
    }

    // Pauli-Z
    public static Matrix Z() {
        return new Matrix(new Complex[][] {
                { Complex.ONE, Complex.ZERO },
                { Complex.ZERO, new Complex(-1, 0) }
        });
    }

    // Hadamard (Superposition)
    public static Matrix H() {
        double val = 1.0 / Math.sqrt(2.0);
        return new Matrix(new Complex[][] {
                { new Complex(val, 0), new Complex(val, 0) },
                { new Complex(val, 0), new Complex(-val, 0) }
        });
    }

    // CNOT (2-qubit)
    // Control: 0, Target: 1 (Standard CNOT)
    public static Matrix CNOT() {
        return new Matrix(new Complex[][] {
                { Complex.ONE, Complex.ZERO, Complex.ZERO, Complex.ZERO },
                { Complex.ZERO, Complex.ONE, Complex.ZERO, Complex.ZERO },
                { Complex.ZERO, Complex.ZERO, Complex.ZERO, Complex.ONE },
                { Complex.ZERO, Complex.ZERO, Complex.ONE, Complex.ZERO }
        });
    }
}
