package com.capgemini.training.arrays.level1;

import java.util.Scanner;

public class MultiplicationTable {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int TABLE_SIZE = 10;

        int[] multiplicationResults = new int[TABLE_SIZE];

        // Take number input
        System.out.print("Enter a number: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Enter an integer.");
            scanner.next();
            System.out.print("Enter a number: ");
        }

        int number = scanner.nextInt();

        // Calculate multiplication table and store results
        for (int i = 0; i < multiplicationResults.length; i++) {
            multiplicationResults[i] = number * (i + 1);
        }

        // Display multiplication table
        for (int i = 0; i < multiplicationResults.length; i++) {
            System.out.println(number + " * " + (i + 1) + " = "
                    + multiplicationResults[i]);
        }

        scanner.close();
    }
}