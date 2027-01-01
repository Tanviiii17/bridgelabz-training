package com.capgemini.training.strings.extras;

import java.util.Scanner;

public class ExtraToggleCase {

    public static String toggleCase(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);

            if (character >= 'A' && character <= 'Z') {
                character = (char) (character + 32);
            } else if (character >= 'a' && character <= 'z') {
                character = (char) (character - 32);
            }

            result += character;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        System.out.println("Toggled String: " + toggleCase(text));

        scanner.close();
    }
}