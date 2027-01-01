package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class CharacterTypeDisplay {

    public static String checkCharacter(char character) {
        if (character >= 'A' && character <= 'Z') {
            character = (char) (character + 32);
        }

        if (character >= 'a' && character <= 'z') {
            if (character == 'a' || character == 'e'
                    || character == 'i' || character == 'o'
                    || character == 'u') {
                return "Vowel";
            }

            return "Consonant";
        }

        return "Not a Letter";
    }

    public static String[][] classifyCharacters(String text) {
        String[][] results = new String[text.length()][2];

        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);

            results[i][0] = String.valueOf(character);
            results[i][1] = checkCharacter(character);
        }

        return results;
    }

    public static void displayTable(String[][] results) {
        System.out.printf("%-15s %-20s%n", "Character", "Type");

        for (int i = 0; i < results.length; i++) {
            System.out.printf("%-15s %-20s%n",
                    results[i][0], results[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        String[][] results = classifyCharacters(text);

        displayTable(results);

        scanner.close();
    }
}