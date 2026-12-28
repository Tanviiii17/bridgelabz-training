package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class DigitFrequency {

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

        // Count the number of digits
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

        // Extract digits and store them in an array
        tempNumber = number;

        for (int i = 0; i < digits.length; i++) {

            digits[i] = (int) (tempNumber % 10);
            tempNumber = tempNumber / 10;
        }

        int[] frequency = new int[10];

        // Calculate frequency of each digit
        for (int i = 0; i < digits.length; i++) {

            int digit = digits[i];

            frequency[digit]++;
        }

        // Display frequency of each digit
        System.out.println("\nDigit Frequency:");

        for (int i = 0; i < frequency.length; i++) {

            if (frequency[i] > 0) {
                System.out.println(i + " occurs " + frequency[i] + " times");
            }
        }

        scanner.close();
    }
}