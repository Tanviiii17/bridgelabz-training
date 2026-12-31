package com.capgemini.training.methods.level2;

import java.util.Scanner;

public class TeamBMI {

    public static void calculateBMI(double[][] members) {
        for (int i = 0; i < members.length; i++) {
            double weight = members[i][0];
            double heightInMeters = members[i][1] / 100;

            members[i][2] = weight / (heightInMeters * heightInMeters);
        }
    }

    public static String[] findBMIStatus(double[][] members) {
        String[] statuses = new String[members.length];

        for (int i = 0; i < members.length; i++) {
            double bmi = members[i][2];

            if (bmi <= 18.4) {
                statuses[i] = "Underweight";
            } else if (bmi <= 24.9) {
                statuses[i] = "Normal";
            } else if (bmi <= 39.9) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }

        return statuses;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[][] members = new double[10][3];

        for (int i = 0; i < members.length; i++) {
            System.out.println("\nEnter details for member " + (i + 1));

            System.out.print("Enter weight in kg: ");
            members[i][0] = scanner.nextDouble();

            System.out.print("Enter height in cm: ");
            members[i][1] = scanner.nextDouble();

            if (members[i][0] <= 0 || members[i][1] <= 0) {
                System.out.println("Weight and height must be positive.");
                scanner.close();
                return;
            }
        }

        calculateBMI(members);

        String[] statuses = findBMIStatus(members);

        System.out.println("\nBMI Report");
        System.out.printf("%-10s %-15s %-15s %-15s%n",
                "Member", "Weight (kg)", "Height (cm)", "BMI", "Status");

        for (int i = 0; i < members.length; i++) {
            System.out.printf("%-10d %-15.2f %-15.2f %-15.2f %s%n",
                    i + 1,
                    members[i][0],
                    members[i][1],
                    members[i][2],
                    statuses[i]);
        }

        scanner.close();
    }
}