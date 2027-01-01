package com.capgemini.training.strings.extras;

import java.util.Scanner;

public class ExtraAnagramChecker {

    public static boolean areAnagrams(String text1, String text2) {
        if (text1.length() != text2.length()) {
            return false;
        }

        int[] frequency = new int[256];

        for (int i = 0; i < text1.length(); i++) {
            char character = text1.charAt(i);

            if (character >= 256) {
                return false;
            }

            frequency[character]++;
        }

        for (int i = 0; i < text2.length(); i++) {
            char character = text2.charAt(i);

            if (character >= 256) {
                return false;
            }

            frequency[character]--;

            if (frequency[character] < 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String text1 = scanner.nextLine();

        System.out.print("Enter second string: ");
        String text2 = scanner.nextLine();

        if (areAnagrams(text1, text2)) {
            System.out.println("The strings are anagrams.");
        } else {
            System.out.println("The strings are not anagrams.");
        }

        scanner.close();
    }
}