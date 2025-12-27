package com.antigravity.quantum.math;

public class Complex {
    public final double real;
    public final double imag;

    public static final Complex ZERO = new Complex(0, 0);
    public static final Complex ONE = new Complex(1, 0);
    public static final Complex I = new Complex(0, 1);

    public Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    public Complex add(Complex b) {
        return new Complex(this.real + b.real, this.imag + b.imag);
    }

    public Complex subtract(Complex b) {
        return new Complex(this.real - b.real, this.imag - b.imag);
    }

    public Complex multiply(Complex b) {
        return new Complex(this.real * b.real - this.imag * b.imag,
                this.real * b.imag + this.imag * b.real);
    }

    public Complex multiply(double scalar) {
        return new Complex(this.real * scalar, this.imag * scalar);
    }

    public double abs() {
        return Math.sqrt(real * real + imag * imag);
    }

    public double absSq() {
        return real * real + imag * imag;
    }

    @Override
    public String toString() {
        if (imag >= 0)
            return String.format("%.2f + %.2fi", real, imag);
        else
            return String.format("%.2f - %.2fi", real, -imag);
    }
}
