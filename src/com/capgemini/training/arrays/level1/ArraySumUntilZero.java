package com.capgemini.training.arrays.level1;

import java.util.Scanner;

public class ArraySumUntilZero {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int MAX_SIZE = 10;

        double[] numbers = new double[MAX_SIZE];

        double total = 0.0;
        int index = 0;

        // Take input until zero, negative number or maximum size
        while (true) {

            System.out.print("Enter a positive number: ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Enter a valid number.");
                scanner.next();
                System.out.print("Enter a positive number: ");
            }

            double number = scanner.nextDouble();

            // Stop if user enters zero or a negative number
            if (number <= 0) {
                break;
            }

            // Stop if array reaches maximum capacity
            if (index == numbers.length) {
                System.out.println("Array is full. Maximum 10 values allowed.");
                break;
            }

            numbers[index] = number;
            index++;
        }

        // Calculate sum of entered elements
        for (int i = 0; i < index; i++) {
            total += numbers[i];
        }

        // Display stored numbers
        System.out.println("Numbers entered:");

        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
        }

        // Display total sum
        System.out.println("Total sum = " + total);

        scanner.close();
    }
}