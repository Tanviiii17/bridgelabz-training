package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class BMICalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take number of persons
        System.out.print("Enter number of persons: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Enter an integer.");
            scanner.next();
            System.out.print("Enter number of persons: ");
        }

        int personCount = scanner.nextInt();

        while (personCount <= 0) {
            System.out.println("Number of persons must be positive.");
            System.out.print("Enter number of persons: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter an integer.");
                scanner.next();
                System.out.print("Enter number of persons: ");
            }

            personCount = scanner.nextInt();
        }

        // Create arrays for height, weight, BMI and status
        double[] heights = new double[personCount];
        double[] weights = new double[personCount];
        double[] bmiValues = new double[personCount];

        String[] weightStatus = new String[personCount];

        // Take height and weight of each person
        for (int i = 0; i < personCount; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter height in meters: ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid height. Enter again.");
                scanner.next();
                System.out.print("Enter height in meters: ");
            }

            heights[i] = scanner.nextDouble();

            while (heights[i] <= 0 || Double.isInfinite(heights[i])
                    || Double.isNaN(heights[i])) {

                System.out.println("Height must be positive.");
                System.out.print("Enter height in meters: ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Invalid height. Enter again.");
                    scanner.next();
                    System.out.print("Enter height in meters: ");
                }

                heights[i] = scanner.nextDouble();
            }

            System.out.print("Enter weight in kilograms: ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid weight. Enter again.");
                scanner.next();
                System.out.print("Enter weight in kilograms: ");
            }

            weights[i] = scanner.nextDouble();

            while (weights[i] <= 0 || Double.isInfinite(weights[i])
                    || Double.isNaN(weights[i])) {

                System.out.println("Weight must be positive.");
                System.out.print("Enter weight in kilograms: ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Invalid weight. Enter again.");
                    scanner.next();
                    System.out.print("Enter weight in kilograms: ");
                }

                weights[i] = scanner.nextDouble();
            }
        }

        // Calculate BMI and determine weight status
        for (int i = 0; i < personCount; i++) {

            bmiValues[i] = weights[i] / (heights[i] * heights[i]);

            if (bmiValues[i] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmiValues[i] < 25) {
                weightStatus[i] = "Normal";
            } else if (bmiValues[i] < 30) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display BMI details of each person
        System.out.println("\nBMI Report");

        for (int i = 0; i < personCount; i++) {

            System.out.println("\nPerson " + (i + 1));
            System.out.println("Height: " + heights[i] + " meters");
            System.out.println("Weight: " + weights[i] + " kg");
            System.out.printf("BMI: %.2f%n", bmiValues[i]);
            System.out.println("Status: " + weightStatus[i]);
        }

        scanner.close();
    }
}