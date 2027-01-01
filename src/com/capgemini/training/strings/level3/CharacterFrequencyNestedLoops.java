package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class CharacterFrequencyNestedLoops {

    public static String[] findFrequency(String text) {
        char[] characters = text.toCharArray();
        int[] frequency = new int[characters.length];

        for (int i = 0; i < characters.length; i++) {
            frequency[i] = 1;

            if (characters[i] == '0') {
                continue;
            }

            for (int j = i + 1; j < characters.length; j++) {
                if (characters[i] == characters[j]) {
                    frequency[i]++;
                    characters[j] = '0';
                }
            }
        }

        int uniqueCount = 0;

        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != '0') {
                uniqueCount++;
            }
        }

        String[] result = new String[uniqueCount * 2];
        int index = 0;

        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != '0') {
                result[index] = String.valueOf(characters[i]);
                result[index + 1] = String.valueOf(frequency[i]);
                index += 2;
            }
        }

        return result;
    }

    public static void displayFrequency(String[] result) {
        System.out.printf("%-15s %-15s%n", "Character", "Frequency");

        for (int i = 0; i < result.length; i += 2) {
            String character = result[i];

            if (character.equals(" ")) {
                character = "Space";
            }

            System.out.printf("%-15s %-15s%n",
                    character, result[i + 1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        String[] result = findFrequency(text);

        displayFrequency(result);

        scanner.close();
    }
}