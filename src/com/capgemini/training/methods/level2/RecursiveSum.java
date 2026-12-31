package com.capgemini.training.methods.level2;

import java.util.Scanner;

public class RecursiveSum {

    public static long calculateRecursiveSum(int number) {
        if (number == 1) {
            return 1;
        }

        return number + calculateRecursiveSum(number - 1);
    }

    public static long calculateFormulaSum(int number) {
        long sum = (long) number * (number + 1) / 2;
        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = scanner.nextInt();

        if (number < 1) {
            System.out.println("Please enter a natural number.");
        } else if (number > 10000) {
            System.out.println("Please enter a number up to 10000 for recursion.");
        } else {
            long recursiveSum = calculateRecursiveSum(number);
            long formulaSum = calculateFormulaSum(number);

            System.out.println("Sum using recursion: " + recursiveSum);
            System.out.println("Sum using formula: " + formulaSum);

            if (recursiveSum == formulaSum) {
                System.out.println("Both results are correct and equal.");
            } else {
                System.out.println("Both results are different.");
            }
        }

        scanner.close();
    }
}