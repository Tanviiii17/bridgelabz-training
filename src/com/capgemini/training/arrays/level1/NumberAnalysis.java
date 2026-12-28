package com.capgemini.training.arrays.level1;

import java.util.Scanner;

public class NumberAnalysis {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int ARRAY_SIZE = 5;

        int[] numbers = new int[ARRAY_SIZE];

        // Take five numbers from the user
        for (int i = 0; i < numbers.length; i++) {

            System.out.print("Enter number " + (i + 1) + ": ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter an integer.");
                scanner.next();
                System.out.print("Enter number " + (i + 1) + ": ");
            }

            numbers[i] = scanner.nextInt();
        }

        // Analyze each number
        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > 0) {

                System.out.println(numbers[i] + " is positive.");

                if (numbers[i] % 2 == 0) {
                    System.out.println(numbers[i] + " is even.");
                } else {
                    System.out.println(numbers[i] + " is odd.");
                }

            } else if (numbers[i] < 0) {

                System.out.println(numbers[i] + " is negative.");

            } else {

                System.out.println("The number is zero.");
            }
        }

        // Compare first and last elements
        int firstNumber = numbers[0];
        int lastNumber = numbers[numbers.length - 1];

        if (firstNumber == lastNumber) {
            System.out.println("First and last elements are equal.");
        } else if (firstNumber > lastNumber) {
            System.out.println("First element is greater than last element.");
        } else {
            System.out.println("First element is less than last element.");
        }

        scanner.close();
    }
}