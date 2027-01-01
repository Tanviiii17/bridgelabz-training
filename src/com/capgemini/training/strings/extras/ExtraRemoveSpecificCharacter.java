package com.capgemini.training.strings.extras;

import java.util.Scanner;

public class ExtraRemoveSpecificCharacter {

    public static String removeCharacter(String text, char characterToRemove) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != characterToRemove) {
                result += text.charAt(i);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        System.out.print("Enter character to remove: ");
        char character = scanner.nextLine().charAt(0);

        String result = removeCharacter(text, character);

        System.out.println("Modified String: " + result);

        scanner.close();
    }
}