package com.capgemini.training.strings.extras;

import java.util.Scanner;

public class ExtraLongestWord {

    public static String findLongestWord(String sentence) {
        String[] words = sentence.trim().split("\\s+");

        String longestWord = "";

        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > longestWord.length()) {
                longestWord = words[i];
            }
        }

        return longestWord;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();

        if (sentence.trim().isEmpty()) {
            System.out.println("No words found.");
        } else {
            System.out.println("Longest Word: " + findLongestWord(sentence));
        }

        scanner.close();
    }
}