package com.capgemini.training.arrays.level1;

import java.util.Scanner;

public class FizzBuzzArray {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take a positive number from the user
        System.out.print("Enter a positive integer: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Enter an integer.");
            scanner.next();
            System.out.print("Enter a positive integer: ");
        }

        int number = scanner.nextInt();

        while (number <= 0 || number == Integer.MAX_VALUE) {
            System.out.println("Enter a valid positive integer.");
            System.out.print("Enter a positive integer: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter an integer.");
                scanner.next();
                System.out.print("Enter a positive integer: ");
            }

            number = scanner.nextInt();
        }

        // Create a string array to store FizzBuzz results
        String[] results = new String[number + 1];

        // Generate FizzBuzz results
        for (int i = 0; i < results.length; i++) {

            if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                results[i] = "Fizz";
            } else if (i % 5 == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(i);
            }
        }

        // Display results using array positions
        System.out.println("FizzBuzz Results:");

        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + i + " = " + results[i]);
        }

        scanner.close();
    }
}