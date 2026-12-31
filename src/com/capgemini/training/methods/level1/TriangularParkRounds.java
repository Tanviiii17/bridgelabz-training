package com.capgemini.training.methods.level1;

import java.util.Scanner;

public class TriangularParkRounds {

    public static int calculateRounds(double side1, double side2, double side3) {
        double perimeter = side1 + side2 + side3;
        double requiredDistance = 5000;

        int rounds = (int) Math.ceil(requiredDistance / perimeter);
        return rounds;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first side of the triangle: ");
        double side1 = scanner.nextDouble();

        System.out.print("Enter second side of the triangle: ");
        double side2 = scanner.nextDouble();

        System.out.print("Enter third side of the triangle: ");
        double side3 = scanner.nextDouble();

        if (side1 <= 0 || side2 <= 0 || side3 <= 0
                || side1 + side2 <= side3
                || side1 + side3 <= side2
                || side2 + side3 <= side1) {
            System.out.println("Invalid triangle sides.");
        } else {
            int rounds = calculateRounds(side1, side2, side3);
            System.out.println("Number of rounds required: " + rounds);
        }

        scanner.close();
    }
}