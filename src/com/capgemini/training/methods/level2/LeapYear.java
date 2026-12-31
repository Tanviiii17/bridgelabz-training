package com.capgemini.training.methods.level2;

import java.util.Scanner;

public class LeapYear {

    public static boolean isLeapYear(int year) {
        boolean leapYear = false;

        if (year >= 1582) {
            if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                leapYear = true;
            }
        }

        return leapYear;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = scanner.nextInt();

        if (year < 1582) {
            System.out.println("Enter a year from 1582 onwards.");
        } else if (isLeapYear(year)) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }

        scanner.close();
    }
}