package com.capgemini.training.methods.level3;

import java.util.Scanner;

public class NumberFactorProperties {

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

    public static int findGreatestFactor(int[] factors) {
        int greatestFactor = factors[0];

        for (int factor : factors) {
            if (factor > greatestFactor) {
                greatestFactor = factor;
            }
        }

        return greatestFactor;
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

    public static double findProductOfCubes(int[] factors) {
        double product = 1;

        for (int factor : factors) {
            product *= Math.pow(factor, 3);
        }

        return product;
    }

    public static int findProperDivisorSum(int[] factors) {
        int sum = 0;

        for (int i = 0; i < factors.length - 1; i++) {
            sum += factors[i];
        }

        return sum;
    }

    public static boolean isPerfect(int number, int[] factors) {
        return findProperDivisorSum(factors) == number;
    }

    public static boolean isAbundant(int number, int[] factors) {
        return findProperDivisorSum(factors) > number;
    }

    public static boolean isDeficient(int number, int[] factors) {
        return findProperDivisorSum(factors) < number;
    }

    public static int factorial(int number) {
        int factorial = 1;

        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }

        return factorial;
    }

    public static boolean isStrong(int number) {
        int temp = number;
        int sum = 0;

        if (number == 0) {
            return false;
        }

        while (temp > 0) {
            int digit = temp % 10;

            sum += factorial(digit);
            temp /= 10;
        }

        return sum == number;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive number.");
            scanner.close();
            return;
        }

        int[] factors = findFactors(number);

        System.out.print("Factors: ");

        for (int factor : factors) {
            System.out.print(factor + " ");
        }

        System.out.println("\nGreatest Factor: " + findGreatestFactor(factors));
        System.out.println("Sum of Factors: " + findSum(factors));
        System.out.println("Product of Factors: " + findProduct(factors));
        System.out.println("Product of Cubes of Factors: " + findProductOfCubes(factors));

        System.out.println("Perfect Number: " + isPerfect(number, factors));
        System.out.println("Abundant Number: " + isAbundant(number, factors));
        System.out.println("Deficient Number: " + isDeficient(number, factors));
        System.out.println("Strong Number: " + isStrong(number));

        scanner.close();
    }
}