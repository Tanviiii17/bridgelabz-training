package com.capgemini.training.methods.level1;

import java.util.Scanner;

public class ChocolateDistribution {

    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int remainder = number % divisor;
        int quotient = number / divisor;

        int[] results = {remainder, quotient};
        return results;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = scanner.nextInt();

        System.out.print("Enter number of children: ");
        int numberOfChildren = scanner.nextInt();

        if (numberOfChocolates < 0 || numberOfChildren <= 0) {
            System.out.println("Please enter valid values.");
        } else {
            int[] results = findRemainderAndQuotient(
                    numberOfChocolates, numberOfChildren);

            System.out.println("Chocolates each child gets: " + results[1]);
            System.out.println("Remaining chocolates: " + results[0]);
        }

        scanner.close();
    }
}