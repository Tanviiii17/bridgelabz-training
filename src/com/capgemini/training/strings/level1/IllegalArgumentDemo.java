package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class IllegalArgumentDemo {

    public static void generateException(String text) {
        int start = text.length();
        int end = 0;

        String result = text.substring(start, end);

        System.out.println(result);
    }

    public static void handleException(String text) {
        int start = text.length();
        int end = 0;

        try {
            String result = text.substring(start, end);
            System.out.println("Substring: " + result);
        } catch (StringIndexOutOfBoundsException exception) {
            System.out.println("StringIndexOutOfBoundsException handled.");
        } catch (RuntimeException exception) {
            System.out.println("RuntimeException handled.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.next();

        try {
            generateException(text);
        } catch (RuntimeException exception) {
            System.out.println("Exception generated: " + exception.getClass().getSimpleName());
        }

        System.out.println("\nHandling the exception:");

        handleException(text);

        scanner.close();
    }
}