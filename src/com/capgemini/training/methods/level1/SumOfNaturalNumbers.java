package com.capgemini.training.methods.level1;

import java.util.Scanner;

public class SumOfNaturalNumbers {

    public static long calculateSum(int number) {
        long sum = 0;

        for (int i = 1; i <= number; i++) {
            sum += i;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = scanner.nextInt();

        if (number < 1) {
            System.out.println("Please enter a positive number.");
        } else {
            long sum = calculateSum(number);
            System.out.println("Sum of natural numbers: " + sum);
        }

        scanner.close();
    }
}