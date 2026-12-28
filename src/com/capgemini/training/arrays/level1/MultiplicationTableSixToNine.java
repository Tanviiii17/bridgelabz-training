package com.capgemini.training.arrays.level1;

import java.util.Scanner;

public class MultiplicationTableSixToNine {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int START_MULTIPLIER = 6;
        final int END_MULTIPLIER = 9;

        int[] multiplicationResults =
                new int[END_MULTIPLIER - START_MULTIPLIER + 1];

        // Take number input
        System.out.print("Enter a number: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Enter an integer.");
            scanner.next();
            System.out.print("Enter a number: ");
        }

        int number = scanner.nextInt();

        // Calculate multiplication results from 6 to 9
        for (int i = 0; i < multiplicationResults.length; i++) {
            int multiplier = START_MULTIPLIER + i;
            multiplicationResults[i] = number * multiplier;
        }

        // Display multiplication results
        for (int i = 0; i < multiplicationResults.length; i++) {
            int multiplier = START_MULTIPLIER + i;

            System.out.println(number + " * " + multiplier + " = "
                    + multiplicationResults[i]);
        }

        scanner.close();
    }
}