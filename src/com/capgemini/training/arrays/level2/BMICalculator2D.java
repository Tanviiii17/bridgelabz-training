package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class BMICalculator2D {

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

        // Create 2D array for weight, height and BMI
        double[][] personData = new double[personCount][3];

        String[] weightStatus = new String[personCount];

        // Take weight and height input
        for (int i = 0; i < personData.length; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter weight in kilograms: ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid weight. Enter again.");
                scanner.next();
                System.out.print("Enter weight in kilograms: ");
            }

            double weight = scanner.nextDouble();

            while (weight <= 0 || Double.isInfinite(weight)
                    || Double.isNaN(weight)) {

                System.out.println("Weight must be positive.");
                System.out.print("Enter weight in kilograms: ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Invalid weight. Enter again.");
                    scanner.next();
                    System.out.print("Enter weight in kilograms: ");
                }

                weight = scanner.nextDouble();
            }

            System.out.print("Enter height in meters: ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid height. Enter again.");
                scanner.next();
                System.out.print("Enter height in meters: ");
            }

            double height = scanner.nextDouble();

            while (height <= 0 || Double.isInfinite(height)
                    || Double.isNaN(height)) {

                System.out.println("Height must be positive.");
                System.out.print("Enter height in meters: ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Invalid height. Enter again.");
                    scanner.next();
                    System.out.print("Enter height in meters: ");
                }

                height = scanner.nextDouble();
            }

            personData[i][0] = weight;
            personData[i][1] = height;
        }

        // Calculate BMI and determine weight status
        for (int i = 0; i < personData.length; i++) {

            double weight = personData[i][0];
            double height = personData[i][1];

            double bmi = weight / (height * height);

            personData[i][2] = bmi;

            if (bmi < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmi < 25) {
                weightStatus[i] = "Normal";
            } else if (bmi < 30) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display BMI report
        System.out.println("\nBMI Report");

        for (int i = 0; i < personData.length; i++) {

            System.out.println("\nPerson " + (i + 1));
            System.out.println("Weight: " + personData[i][0] + " kg");
            System.out.println("Height: " + personData[i][1] + " meters");
            System.out.printf("BMI: %.2f%n", personData[i][2]);
            System.out.println("Status: " + weightStatus[i]);
        }

        scanner.close();
    }
}