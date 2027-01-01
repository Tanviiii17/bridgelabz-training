package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class StringAnagramChecker {

    public static boolean areAnagrams(String text1, String text2) {
        if (text1.length() != text2.length()) {
            return false;
        }

        int[] frequency1 = new int[256];
        int[] frequency2 = new int[256];

        for (int i = 0; i < text1.length(); i++) {
            char character1 = text1.charAt(i);
            char character2 = text2.charAt(i);

            if (character1 >= 256 || character2 >= 256) {
                return false;
            }

            frequency1[character1]++;
            frequency2[character2]++;
        }

        for (int i = 0; i < 256; i++) {
            if (frequency1[i] != frequency2[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first text: ");
        String text1 = scanner.nextLine();

        System.out.print("Enter second text: ");
        String text2 = scanner.nextLine();

        boolean result = areAnagrams(text1, text2);

        if (result) {
            System.out.println("The given texts are anagrams.");
        } else {
            System.out.println("The given texts are not anagrams.");
        }

        scanner.close();
    }
}