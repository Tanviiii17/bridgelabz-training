package com.capgemini.training.arrays.level1;

import java.util.Scanner;

public class NumberFactors {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int maxFactor = 10;
        int[] factors = new int[maxFactor];

        int index = 0;

        // Take a positive number from the user
        System.out.print("Enter a positive number: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Enter an integer.");
            scanner.next();
            System.out.print("Enter a positive number: ");
        }

        int number = scanner.nextInt();

        while (number <= 0) {
            System.out.println("Number must be greater than zero.");
            System.out.print("Enter a positive number: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter an integer.");
                scanner.next();
                System.out.print("Enter a positive number: ");
            }

            number = scanner.nextInt();
        }

        // Find all factors of the number
        for (int i = 1; i <= number; i++) {

            if (number % i == 0) {

                // Increase array size when it becomes full
                if (index == factors.length) {

                    maxFactor = maxFactor * 2;

                    int[] temp = new int[maxFactor];

                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }

                    factors = temp;
                }

                // Store the factor in the array
                factors[index] = i;
                index++;
            }
        }

        // Display all factors
        System.out.println("Factors of " + number + ":");

        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }

        System.out.println();

        scanner.close();
    }
}