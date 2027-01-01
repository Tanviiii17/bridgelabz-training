package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class StringIndexOutOfBoundsDemo {

    public static void generateException(String text) {
        char character = text.charAt(text.length());

        System.out.println("Character: " + character);
    }

    public static void handleException(String text) {
        try {
            char character = text.charAt(text.length());
            System.out.println("Character: " + character);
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
        } catch (StringIndexOutOfBoundsException exception) {
            System.out.println("Exception generated: StringIndexOutOfBoundsException");
        }

        System.out.println("\nHandling the exception:");

        handleException(text);

        scanner.close();
    }
}