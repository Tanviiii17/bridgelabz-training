package com.capgemini.training.arrays.level1;

import java.util.Scanner;

public class OddEvenArrays {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take a positive natural number
        System.out.print("Enter a natural number: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Enter a positive integer.");
            scanner.next();
            System.out.print("Enter a natural number: ");
        }

        int number = scanner.nextInt();

        while (number <= 0) {
            System.out.println("Number must be greater than zero.");
            System.out.print("Enter a natural number: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a positive integer.");
                scanner.next();
                System.out.print("Enter a natural number: ");
            }

            number = scanner.nextInt();
        }

        // Create odd and even arrays
        int arraySize = number / 2 + 1;

        int[] oddNumbers = new int[arraySize];
        int[] evenNumbers = new int[arraySize];

        int oddIndex = 0;
        int evenIndex = 0;

        // Separate odd and even numbers
        for (int i = 1; i <= number; i++) {

            if (i % 2 == 0) {
                evenNumbers[evenIndex] = i;
                evenIndex++;
            } else {
                oddNumbers[oddIndex] = i;
                oddIndex++;
            }
        }

        // Display odd numbers
        System.out.println("Odd numbers:");

        for (int i = 0; i < oddIndex; i++) {
            System.out.print(oddNumbers[i] + " ");
        }

        // Display even numbers
        System.out.println("\nEven numbers:");

        for (int i = 0; i < evenIndex; i++) {
            System.out.print(evenNumbers[i] + " ");
        }

        System.out.println();

        scanner.close();
    }
}