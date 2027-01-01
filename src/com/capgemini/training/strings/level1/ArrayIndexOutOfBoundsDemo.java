package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class ArrayIndexOutOfBoundsDemo {

    public static void generateException(String[] names) {
        String name = names[names.length];

        System.out.println("Name: " + name);
    }

    public static void handleException(String[] names) {
        try {
            String name = names[names.length];
            System.out.println("Name: " + name);
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("ArrayIndexOutOfBoundsException handled.");
        } catch (RuntimeException exception) {
            System.out.println("RuntimeException handled.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] names = new String[3];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = scanner.next();
        }

        try {
            generateException(names);
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("Exception generated: ArrayIndexOutOfBoundsException");
        }

        System.out.println("\nHandling the exception:");

        handleException(names);

        scanner.close();
    }
}