package com.capgemini.training.builtinfunctions.logicbuilding;

import java.util.Scanner;

public class FactorialUsingRecursion {

    public static long calculateFactorial(int number) {
        if (number == 0 || number == 1) {
            return 1;
        }

        return number * calculateFactorial(number - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number between 0 and 20: ");
        int number = scanner.nextInt();

        if (number < 0 || number > 20) {
            System.out.println("Please enter a number between 0 and 20.");
        } else {
            long result = calculateFactorial(number);

            System.out.println("Factorial of " + number + " is " + result);
        }

        scanner.close();
    }
}