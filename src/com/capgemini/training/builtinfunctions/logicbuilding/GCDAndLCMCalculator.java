package com.capgemini.training.builtinfunctions.logicbuilding;

import java.util.Scanner;

public class GCDAndLCMCalculator {

    public static long findGCD(long number1, long number2) {
        number1 = Math.abs(number1);
        number2 = Math.abs(number2);

        while (number2 != 0) {
            long remainder = number1 % number2;
            number1 = number2;
            number2 = remainder;
        }

        return number1;
    }

    public static long findLCM(long number1, long number2) {
        if (number1 == 0 || number2 == 0) {
            return 0;
        }

        long gcd = findGCD(number1, number2);

        return Math.abs((number1 / gcd) * number2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        long number1 = scanner.nextLong();

        System.out.print("Enter second number: ");
        long number2 = scanner.nextLong();

        long gcd = findGCD(number1, number2);
        long lcm = findLCM(number1, number2);

        System.out.println("GCD: " + gcd);
        System.out.println("LCM: " + lcm);

        scanner.close();
    }
}