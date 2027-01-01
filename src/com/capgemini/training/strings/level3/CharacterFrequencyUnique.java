package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class CharacterFrequencyUnique {

    public static char[] findUniqueCharacters(String text) {
        char[] temporary = new char[text.length()];
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            boolean isUnique = true;

            for (int j = 0; j < count; j++) {
                if (temporary[j] == text.charAt(i)) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                temporary[count] = text.charAt(i);
                count++;
            }
        }

        char[] uniqueCharacters = new char[count];

        for (int i = 0; i < count; i++) {
            uniqueCharacters[i] = temporary[i];
        }

        return uniqueCharacters;
    }

    public static String[][] findFrequency(String text) {
        char[] uniqueCharacters = findUniqueCharacters(text);

        String[][] result = new String[uniqueCharacters.length][2];

        for (int i = 0; i < uniqueCharacters.length; i++) {
            int count = 0;

            for (int j = 0; j < text.length(); j++) {
                if (uniqueCharacters[i] == text.charAt(j)) {
                    count++;
                }
            }

            result[i][0] = String.valueOf(uniqueCharacters[i]);
            result[i][1] = String.valueOf(count);
        }

        return result;
    }

    public static void displayFrequency(String[][] result) {
        System.out.printf("%-15s %-15s%n", "Character", "Frequency");

        for (int i = 0; i < result.length; i++) {
            String character = result[i][0];

            if (character.equals(" ")) {
                character = "Space";
            }

            System.out.printf("%-15s %-15s%n",
                    character, result[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        String[][] result = findFrequency(text);

        displayFrequency(result);

        scanner.close();
    }
}