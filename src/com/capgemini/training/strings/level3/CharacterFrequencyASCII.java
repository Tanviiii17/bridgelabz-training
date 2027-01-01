package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class CharacterFrequencyASCII {

    public static String[][] findCharacterFrequency(String text) {
        int[] frequency = new int[256];

        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);

            if (character < 256) {
                frequency[character]++;
            }
        }

        int uniqueCount = 0;

        for (int i = 0; i < 256; i++) {
            if (frequency[i] > 0) {
                uniqueCount++;
            }
        }

        String[][] result = new String[uniqueCount][2];
        int index = 0;

        for (int i = 0; i < 256; i++) {
            if (frequency[i] > 0) {
                result[index][0] = String.valueOf((char) i);
                result[index][1] = String.valueOf(frequency[i]);
                index++;
            }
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

        String[][] result = findCharacterFrequency(text);

        displayFrequency(result);

        scanner.close();
    }
}