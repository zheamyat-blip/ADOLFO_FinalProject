/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package adolfo_finalproject;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class ADOLFO_FinalProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // DerivativeSimulatorApp.java
        // This is the driver class. It handles user input and displays the results.
        Scanner input = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("     DERIVATIVE BY FIRST PRINCIPLES SIMULATOR");
        System.out.println("==============================================");
        System.out.println("This program uses the quadratic function:");
        System.out.println("f(x) = ax^2 + bx + c");
        System.out.println();

        // Get the polynomial coefficients from the user.
        System.out.print("Enter coefficient a: ");
        double a = input.nextDouble();

        System.out.print("Enter coefficient b: ");
        double b = input.nextDouble();

        System.out.print("Enter coefficient c: ");
        double c = input.nextDouble();

        // Ask for the x-value where the derivative will be estimated.
        System.out.print("Enter the x-value: ");
        double x = input.nextDouble();

        // Create the model object using the parameterized constructor.
        DerivativeSimulator simulator = new DerivativeSimulator(a, b, c, 0.1);

        System.out.println();
        System.out.println("Polynomial: " + simulator.getPolynomial());
        System.out.printf("Selected x-value: %.4f%n", x);

        // Calculate the exact answer once for comparison.
        double exactAnswer = simulator.calculateExactDerivative(x);

        System.out.println();
        System.out.println("Exact derivative using the power rule:");
        System.out.printf("f'(x) = 2ax + b = %.6f%n", exactAnswer);

        // The array contains different h values.
        // As h gets smaller, the difference quotient approaches the derivative.
        double[] hValues = {1.0, 0.1, 0.01, 0.001, 0.0001, 0.00001};

        System.out.println();
        System.out.println("PARAMETRIC SWEEP RESULTS");
        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-14s %-20s %-20s%n",
                "Step size (h)", "Difference Quotient", "Absolute Error");
        System.out.println("----------------------------------------------------------------");

        // Loop through every h value and print an aligned table.
        for (int i = 0; i < hValues.length; i++) {
            double h = hValues[i];

            // Update the model's step size through its validated setter.
            simulator.setStepSize(h);

            double estimate = simulator.calculateWithCurrentStep(x);
            double error = simulator.calculateAbsoluteError(x, h);

            System.out.printf("%-14.5f %-20.8f %-20.8f%n",
                    h, estimate, error);
        }

        System.out.println("----------------------------------------------------------------");
        System.out.println("Observation:");
        System.out.println("When h becomes smaller, the difference quotient");
        System.out.println("generally gets closer to the exact derivative.");
        System.out.println("Very small h values may show rounding effects.");

        input.close();
    }
}

