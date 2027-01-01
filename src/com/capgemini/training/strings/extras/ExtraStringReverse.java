package com.capgemini.training.strings.extras;

import java.util.Scanner;

public class ExtraStringReverse {

    public static String reverseString(String text) {
        String reversed = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }

        return reversed;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        String result = reverseString(text);

        System.out.println("Reversed String: " + result);

        scanner.close();
    }
}