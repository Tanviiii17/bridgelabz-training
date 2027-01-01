package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class StringWordSplitter {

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
            char character = text.charAt(i);

            if (character != ' ' && !insideWord) {
                wordCount++;
                insideWord = true;
            } else if (character == ' ') {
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

                    words[wordIndex] = word;
                    wordIndex++;
                }

                start = i + 1;
            }
        }

        return words;
    }

    public static boolean compareArrays(String[] array1, String[] array2) {
        if (array1.length != array2.length) {
            return false;
        }

        for (int i = 0; i < array1.length; i++) {
            if (!array1[i].equals(array2[i])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter complete text: ");
        String text = scanner.nextLine();

        String[] userDefinedWords = splitWords(text);
        String[] builtInWords = text.trim().isEmpty()
                ? new String[0]
                : text.trim().split("\\s+");

        System.out.println("\nWords using user-defined method:");

        for (String word : userDefinedWords) {
            System.out.println(word);
        }

        System.out.println("\nWords using split():");

        for (String word : builtInWords) {
            System.out.println(word);
        }

        boolean result = compareArrays(userDefinedWords, builtInWords);

        System.out.println("\nBoth arrays are same: " + result);

        scanner.close();
    }
}