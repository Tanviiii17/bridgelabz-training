package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class TeamBMICalculator {

    public static String getBMIStatus(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    public static String[] calculateBMI(double weight, double height) {
        double heightInMeters = height / 100;
        double bmi = weight / (heightInMeters * heightInMeters);

        String[] result = new String[2];
        result[0] = String.format("%.2f", bmi);
        result[1] = getBMIStatus(bmi);

        return result;
    }

    public static String[][] createBMIReport(double[][] details) {
        String[][] report = new String[details.length][4];

        for (int i = 0; i < details.length; i++) {
            double weight = details[i][0];
            double height = details[i][1];

            String[] bmiResult = calculateBMI(weight, height);

            report[i][0] = String.valueOf(height);
            report[i][1] = String.valueOf(weight);
            report[i][2] = bmiResult[0];
            report[i][3] = bmiResult[1];
        }

        return report;
    }

    public static void displayReport(String[][] report) {
        System.out.printf("%-10s %-15s %-15s %-15s %-15s%n",
                "Person", "Height(cm)", "Weight(kg)", "BMI", "Status");

        for (int i = 0; i < report.length; i++) {
            System.out.printf("%-10d %-15s %-15s %-15s %-15s%n",
                    i + 1, report[i][0], report[i][1],
                    report[i][2], report[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[][] details = new double[10][2];

        for (int i = 0; i < details.length; i++) {
            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter weight in kg: ");
            details[i][0] = scanner.nextDouble();

            System.out.print("Enter height in cm: ");
            details[i][1] = scanner.nextDouble();

            if (details[i][0] <= 0 || details[i][1] <= 0) {
                System.out.println("Weight and height must be positive.");
                i--;
            }
        }

        String[][] report = createBMIReport(details);

        System.out.println("\nBMI Report:");
        displayReport(report);

        scanner.close();
    }
}