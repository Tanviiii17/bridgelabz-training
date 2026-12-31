package com.capgemini.training.methods.level1;

import java.util.Scanner;

public class TrigonometricFunctions {

    public static double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle);

        double sine = Math.sin(radians);
        double cosine = Math.cos(radians);
        double tangent = Math.tan(radians);

        double[] results = {sine, cosine, tangent};
        return results;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter angle in degrees: ");
        double angle = scanner.nextDouble();

        double[] results = calculateTrigonometricFunctions(angle);

        System.out.printf("Sine: %.4f%n", results[0]);
        System.out.printf("Cosine: %.4f%n", results[1]);

        if (Math.abs(results[1]) < 1e-10) {
            System.out.println("Tangent: Undefined");
        } else {
            System.out.printf("Tangent: %.4f%n", results[2]);
        }

        scanner.close();
    }
}