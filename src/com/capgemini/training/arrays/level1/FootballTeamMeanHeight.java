package com.capgemini.training.arrays.level1;

import java.util.Scanner;

public class FootballTeamMeanHeight {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int PLAYER_COUNT = 11;

        double[] heights = new double[PLAYER_COUNT];

        double totalHeight = 0.0;
        double meanHeight;

        // Take height input for all 11 players
        for (int i = 0; i < heights.length; i++) {

            System.out.print("Enter height of player " + (i + 1) + ": ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Enter a valid height.");
                scanner.next();
                System.out.print("Enter height of player " + (i + 1) + ": ");
            }

            double height = scanner.nextDouble();

            while (height <= 0) {
                System.out.println("Height must be greater than zero.");
                System.out.print("Enter height of player " + (i + 1) + ": ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Invalid input. Enter a valid height.");
                    scanner.next();
                    System.out.print("Enter height of player " + (i + 1) + ": ");
                }

                height = scanner.nextDouble();
            }

            heights[i] = height;
        }

        // Calculate total height
        for (int i = 0; i < heights.length; i++) {
            totalHeight += heights[i];
        }

        // Calculate mean height
        meanHeight = totalHeight / heights.length;

        // Display result
        System.out.println("Total height = " + totalHeight);
        System.out.println("Mean height of football team = " + meanHeight);

        scanner.close();
    }
}