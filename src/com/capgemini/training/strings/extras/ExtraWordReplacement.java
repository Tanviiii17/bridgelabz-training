package com.capgemini.training.strings.extras;

import java.util.Scanner;

public class ExtraWordReplacement {

    public static String replaceWord(
            String sentence, String oldWord, String newWord) {

        if (oldWord.isEmpty()) {
            return sentence;
        }

        String result = "";
        int i = 0;

        while (i < sentence.length()) {
            boolean matches = true;

            if (i + oldWord.length() <= sentence.length()) {
                for (int j = 0; j < oldWord.length(); j++) {
                    if (sentence.charAt(i + j) != oldWord.charAt(j)) {
                        matches = false;
                        break;
                    }
                }
            } else {
                matches = false;
            }

            boolean leftBoundary = i == 0
                    || !Character.isLetterOrDigit(sentence.charAt(i - 1));

            int endIndex = i + oldWord.length();

            boolean rightBoundary = endIndex == sentence.length()
                    || !Character.isLetterOrDigit(sentence.charAt(endIndex));

            if (matches && leftBoundary && rightBoundary) {
                result += newWord;
                i += oldWord.length();
            } else {
                result += sentence.charAt(i);
                i++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();

        System.out.print("Enter the word to replace: ");
        String oldWord = scanner.nextLine();

        System.out.print("Enter the new word: ");
        String newWord = scanner.nextLine();

        String result = replaceWord(sentence, oldWord, newWord);

        System.out.println("Modified Sentence: " + result);

        scanner.close();
    }
}