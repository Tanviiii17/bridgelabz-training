package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class NumberFormatDemo {

    public static void generateException(String text) {
        int number = Integer.parseInt(text);

        System.out.println("Converted number: " + number);
    }

    public static void handleException(String text) {
        try {
            int number = Integer.parseInt(text);
            System.out.println("Converted number: " + number);
        } catch (NumberFormatException exception) {
            System.out.println("NumberFormatException handled: Invalid number format.");
        } catch (RuntimeException exception) {
            System.out.println("RuntimeException handled.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a value: ");
        String text = scanner.next();

        try {
            generateException(text);
        } catch (NumberFormatException exception) {
            System.out.println("Exception generated: NumberFormatException");
        }

        System.out.println("\nHandling the exception:");

        handleException(text);

        scanner.close();
    }
}