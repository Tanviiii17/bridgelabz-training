package com.capgemini.training.builtinfunctions.logicbuilding;

import java.util.Scanner;

public class FibonacciSequenceGenerator {

    public static void generateFibonacci(int terms) {
        long first = 0;
        long second = 1;

        for (int i = 1; i <= terms; i++) {
            System.out.print(first + " ");

            long next = first + second;
            first = second;
            second = next;
        }

        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int terms = scanner.nextInt();

        if (terms <= 0) {
            System.out.println("Enter a positive number of terms.");
        } else if (terms > 92) {
            System.out.println("Please enter at most 92 terms.");
        } else {
            generateFibonacci(terms);
        }

        scanner.close();
    }
}