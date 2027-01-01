package com.capgemini.training.builtinfunctions.logicbuilding;

import java.util.Scanner;

public class MaximumOfThreeNumbers {

    public static int findMaximum(int number1, int number2, int number3) {
        int maximum = number1;

        if (number2 > maximum) {
            maximum = number2;
        }

        if (number3 > maximum) {
            maximum = number3;
        }

        return maximum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int number1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int number2 = scanner.nextInt();

        System.out.print("Enter third number: ");
        int number3 = scanner.nextInt();

        int maximum = findMaximum(number1, number2, number3);

        System.out.println("Maximum number: " + maximum);

        scanner.close();
    }
}