package com.capgemini.training.strings.extras;

import java.util.Scanner;

public class ExtraMostFrequentCharacter {

    public static char findMostFrequentCharacter(String text) {
        if (text.isEmpty()) {
            return '\0';
        }

        char mostFrequent = text.charAt(0);
        int maximumFrequency = 0;

        for (int i = 0; i < text.length(); i++) {
            char currentCharacter = text.charAt(i);
            int frequency = 0;

            for (int j = 0; j < text.length(); j++) {
                if (text.charAt(j) == currentCharacter) {
                    frequency++;
                }
            }

            if (frequency > maximumFrequency) {
                maximumFrequency = frequency;
                mostFrequent = currentCharacter;
            }
        }

        return mostFrequent;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        if (text.isEmpty()) {
            System.out.println("String cannot be empty.");
        } else {
            char result = findMostFrequentCharacter(text);

            System.out.println("Most Frequent Character: '" + result + "'");
        }

        scanner.close();
    }
}