package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class LargestSecondLargestDigit {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int MAX_DIGITS = 10;

        int[] digits = new int[MAX_DIGITS];

        int index = 0;

        // Take number input
        System.out.print("Enter a positive number: ");

        while (!scanner.hasNextLong()) {
            System.out.println("Invalid input. Enter an integer.");
            scanner.next();
            System.out.print("Enter a positive number: ");
        }

        long number = scanner.nextLong();

        while (number <= 0) {
            System.out.println("Enter a positive number.");
            System.out.print("Enter a positive number: ");

            while (!scanner.hasNextLong()) {
                System.out.println("Invalid input. Enter an integer.");
                scanner.next();
                System.out.print("Enter a positive number: ");
            }

            number = scanner.nextLong();
        }

        // Extract digits and store them in the array
        while (number > 0) {

            if (index == digits.length) {
                break;
            }

            digits[index] = (int) (number % 10);
            number = number / 10;

            index++;
        }

        int largest = 0;
        int secondLargest = -1;

        // Find largest and second largest distinct digit
        for (int i = 0; i < index; i++) {

            if (digits[i] > largest) {

                secondLargest = largest;
                largest = digits[i];

            } else if (digits[i] < largest && digits[i] > secondLargest) {

                secondLargest = digits[i];
            }
        }

        // Display results
        System.out.println("Largest digit: " + largest);

        if (secondLargest == -1) {
            System.out.println("Second largest distinct digit does not exist.");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }

        scanner.close();
    }
}