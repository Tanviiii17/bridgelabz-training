package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class ShortestLongestWords {

    public static String[] splitWords(String text) {
        String trimmedText = text.trim();

        if (trimmedText.isEmpty()) {
            return new String[0];
        }

        int wordCount = 1;

        for (int i = 0; i < trimmedText.length(); i++) {
            if (trimmedText.charAt(i) == ' ') {
                wordCount++;
            }
        }

        String[] words = new String[wordCount];
        int wordIndex = 0;
        String word = "";

        for (int i = 0; i < trimmedText.length(); i++) {
            char character = trimmedText.charAt(i);

            if (character == ' ') {
                words[wordIndex] = word;
                wordIndex++;
                word = "";
            } else {
                word += character;
            }
        }

        words[wordIndex] = word;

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
            table[i][0] = words[i];
            table[i][1] = String.valueOf(findWordLength(words[i]));
        }

        return table;
    }

    public static int[] findShortestAndLongest(String[][] table) {
        if (table.length == 0) {
            return new int[]{-1, -1};
        }

        int shortestIndex = 0;
        int longestIndex = 0;

        for (int i = 1; i < table.length; i++) {
            int currentLength = Integer.parseInt(table[i][1]);
            int shortestLength = Integer.parseInt(table[shortestIndex][1]);
            int longestLength = Integer.parseInt(table[longestIndex][1]);

            if (currentLength < shortestLength) {
                shortestIndex = i;
            }

            if (currentLength > longestLength) {
                longestIndex = i;
            }
        }

        return new int[]{shortestIndex, longestIndex};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter complete text: ");
        String text = scanner.nextLine();

        String[] words = splitWords(text);
        String[][] table = createWordLengthTable(words);

        if (table.length == 0) {
            System.out.println("No words found.");
        } else {
            int[] indexes = findShortestAndLongest(table);

            System.out.println("Shortest word: " + table[indexes[0]][0]);
            System.out.println("Shortest word length: " + table[indexes[0]][1]);

            System.out.println("Longest word: " + table[indexes[1]][0]);
            System.out.println("Longest word length: " + table[indexes[1]][1]);
        }

        scanner.close();
    }
}