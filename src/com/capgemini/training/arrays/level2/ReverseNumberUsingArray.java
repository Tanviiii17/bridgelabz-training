package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class ReverseNumberUsingArray {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take number input
        System.out.print("Enter a positive number: ");

        while (!scanner.hasNextLong()) {
            System.out.println("Invalid input. Enter an integer.");
            scanner.next();
            System.out.print("Enter a positive number: ");
        }

        long number = scanner.nextLong();

        while (number < 0) {
            System.out.println("Enter a non-negative number.");
            System.out.print("Enter a positive number: ");

            while (!scanner.hasNextLong()) {
                System.out.println("Invalid input. Enter an integer.");
                scanner.next();
                System.out.print("Enter a positive number: ");
            }

            number = scanner.nextLong();
        }

        // Count digits in the number
        long tempNumber = number;
        int digitCount = 0;

        if (tempNumber == 0) {
            digitCount = 1;
        } else {

            while (tempNumber > 0) {
                digitCount++;
                tempNumber = tempNumber / 10;
            }
        }

        int[] digits = new int[digitCount];
        int[] reverseDigits = new int[digitCount];

        // Extract digits and store them in an array
        tempNumber = number;

        for (int i = 0; i < digits.length; i++) {

            digits[i] = (int) (tempNumber % 10);
            tempNumber = tempNumber / 10;
        }

        // Store digits in reverse order
        for (int i = 0; i < digits.length; i++) {
            reverseDigits[i] = digits[digits.length - 1 - i];
        }

        // Display original digits
        System.out.println("Original digits:");

        for (int i = 0; i < digits.length; i++) {
            System.out.print(digits[i] + " ");
        }

        // Display reversed number
        System.out.println("\nReversed number:");

        for (int i = 0; i < reverseDigits.length; i++) {
            System.out.print(reverseDigits[i]);
        }

        System.out.println();

        scanner.close();
    }
}