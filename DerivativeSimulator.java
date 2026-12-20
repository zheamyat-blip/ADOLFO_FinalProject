/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adolfo_finalproject;

/**
 *
 * @author Admin
 */
public class DerivativeSimulator {
    // Private attributes: these values cannot be changed directly from Main.
    private double a;
    private double b;
    private double c;
    private double stepSize;

    // Default constructor: gives the program a simple starting polynomial.
    public DerivativeSimulator() {
        setA(1.0);
        setB(0.0);
        setC(0.0);
        setStepSize(0.1);
    }

    // Parameterized constructor: accepts the user's polynomial and step size.
    public DerivativeSimulator(double a, double b, double c, double stepSize) {
        setA(a);
        setB(b);
        setC(c);
        setStepSize(stepSize);
    }

    // Setters validate the values before saving them.
    // Polynomial coefficients may be positive, negative, or zero.
    public void setA(double a) {
        if (Double.isFinite(a)) {
            this.a = a;
        } else {
            System.out.println("Invalid value for a. Using 0 instead.");
            this.a = 0.0;
        }
    }

    public void setB(double b) {
        if (Double.isFinite(b)) {
            this.b = b;
        } else {
            System.out.println("Invalid value for b. Using 0 instead.");
            this.b = 0.0;
        }
    }

    public void setC(double c) {
        if (Double.isFinite(c)) {
            this.c = c;
        } else {
            System.out.println("Invalid value for c. Using 0 instead.");
            this.c = 0.0;
        }
    }

    // A step size must be greater than zero.
    public void setStepSize(double stepSize) {
        if (Double.isFinite(stepSize) && stepSize > 0) {
            this.stepSize = stepSize;
        } else {
            System.out.println("Invalid step size. Using 0.1 instead.");
            this.stepSize = 0.1;
        }
    }

    // Getters allow other classes to read the private attributes safely.
    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }

    public double getStepSize() {
        return stepSize;
    }

    // Method 1: evaluates f(x) = ax^2 + bx + c.
    public double evaluateFunction(double x) {
        return (a * x * x) + (b * x) + c;
    }

    // Method 2: calculates the difference quotient from first principles.
    // Formula: [f(x + h) - f(x)] / h
    public double calculateDifferenceQuotient(double x, double h) {
        if (!Double.isFinite(h) || h <= 0) {
            System.out.println("Error: h must be a positive number.");
            return Double.NaN;
        }

        double firstValue = evaluateFunction(x + h);
        double secondValue = evaluateFunction(x);

        return (firstValue - secondValue) / h;
    }

    // Method 3: calculates the exact derivative using the power rule.
    // For f(x) = ax^2 + bx + c, f'(x) = 2ax + b.
    public double calculateExactDerivative(double x) {
        return (2 * a * x) + b;
    }

    // Method 4: finds the absolute difference between the two answers.
    public double calculateAbsoluteError(double x, double h) {
        double estimated = calculateDifferenceQuotient(x, h);
        double exact = calculateExactDerivative(x);

        if (Double.isNaN(estimated)) {
            return Double.NaN;
        }

        return Math.abs(exact - estimated);
    }

    // Method 5: returns the difference quotient using the current step size.
    public double calculateWithCurrentStep(double x) {
        return calculateDifferenceQuotient(x, stepSize);
    }

    // Method 6: returns a short description of the polynomial.
    public String getPolynomial() {
        return String.format("f(x) = %.2fx^2 + %.2fx + %.2f", a, b, c);
    }
}



