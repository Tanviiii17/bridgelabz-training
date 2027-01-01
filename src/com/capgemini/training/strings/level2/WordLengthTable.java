package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class WordLengthTable {

    public static int findStringLength(String text) {
        int count = 0;

        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException exception) {
            return count;
        }
    }

    public static String[] splitWords(String text) {
        int textLength = findStringLength(text);
        int wordCount = 0;
        boolean insideWord = false;

        for (int i = 0; i < textLength; i++) {
            if (text.charAt(i) != ' ' && !insideWord) {
                wordCount++;
                insideWord = true;
            } else if (text.charAt(i) == ' ') {
                insideWord = false;
            }
        }

        String[] words = new String[wordCount];
        int wordIndex = 0;
        int start = 0;

        for (int i = 0; i <= textLength; i++) {
            if (i == textLength || text.charAt(i) == ' ') {
                if (start < i) {
                    String word = "";

                    for (int j = start; j < i; j++) {
                        word += text.charAt(j);
                    }

                    words[wordIndex++] = word;
                }

                start = i + 1;
            }
        }

        return words;
    }

    public static int findWordLength(String word) {
        int count = 0;

        try {
            while (true) {
                word.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException exception) {
            return count;
        }
    }

    public static String[][] createWordLengthTable(String[] words) {
        String[][] table = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            int wordLength = findWordLength(words[i]);

            table[i][0] = words[i];
            table[i][1] = String.valueOf(wordLength);
        }

        return table;
    }

    public static void displayTable(String[][] table) {
        System.out.printf("%-20s %-15s%n", "Word", "Length");

        for (int i = 0; i < table.length; i++) {
            int length = Integer.parseInt(table[i][1]);

            System.out.printf("%-20s %-15d%n", table[i][0], length);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter complete text: ");
        String text = scanner.nextLine();

        String[] words = splitWords(text);
        String[][] table = createWordLengthTable(words);

        displayTable(table);

        scanner.close();
    }
}