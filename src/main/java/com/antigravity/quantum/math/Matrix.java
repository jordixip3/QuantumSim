package com.antigravity.quantum.math;

public class Matrix {
    private final Complex[][] data;
    public final int size;

    public Matrix(int size) {
        this.size = size;
        data = new Complex[size][size];
        for (int i = 0; i < size; ++i) {
            for (int j = 0; j < size; ++j) {
                data[i][j] = Complex.ZERO;
            }
        }
    }

    public Matrix(Complex[][] data) {
        this.size = data.length;
        this.data = data;
    }

    public Complex get(int r, int c) {
        return data[r][c];
    }

    public void set(int r, int c, Complex val) {
        data[r][c] = val;
    }

    // Tensor Product (Kronecker Product)
    public Matrix tensor(Matrix other) {
        int newSize = this.size * other.size;
        Matrix result = new Matrix(newSize);

        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                // For each scalar in A, multiply by matrix B
                Complex scalar = this.data[i][j];
                for (int m = 0; m < other.size; m++) {
                    for (int n = 0; n < other.size; n++) {
                        int r = i * other.size + m;
                        int c = j * other.size + n;
                        result.set(r, c, scalar.multiply(other.get(m, n)));
                    }
                }
            }
        }
        return result;
    }

    // Multiply Matrix by Vector (State transition)
    public Complex[] multiply(Complex[] vector) {
        if (vector.length != size)
            throw new IllegalArgumentException("Dimension mismatch");
        Complex[] result = new Complex[size];
        for (int i = 0; i < size; i++) {
            Complex sum = Complex.ZERO;
            for (int j = 0; j < size; j++) {
                sum = sum.add(data[i][j].multiply(vector[j]));
            }
            result[i] = sum;
        }
        return result;
    }
}
