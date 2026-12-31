package com.capgemini.training.methods.level2;

import java.util.Scanner;

public class FactorAnalysis {

    public static int[] findFactors(int number) {
        int count = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index] = i;
                index++;
            }
        }

        return factors;
    }

    public static int findSum(int[] factors) {
        int sum = 0;

        for (int factor : factors) {
            sum += factor;
        }

        return sum;
    }

    public static long findProduct(int[] factors) {
        long product = 1;

        for (int factor : factors) {
            product *= factor;
        }

        return product;
    }

    public static double findSumOfSquares(int[] factors) {
        double sum = 0;

        for (int factor : factors) {
            sum += Math.pow(factor, 2);
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive number.");
        } else {
            int[] factors = findFactors(number);

            System.out.print("Factors: ");
            for (int factor : factors) {
                System.out.print(factor + " ");
            }

            int sum = findSum(factors);
            long product = findProduct(factors);
            double sumOfSquares = findSumOfSquares(factors);

            System.out.println("\nSum of factors: " + sum);
            System.out.println("Product of factors: " + product);
            System.out.println("Sum of squares of factors: " + sumOfSquares);
        }

        scanner.close();
    }
}