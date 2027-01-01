package com.capgemini.training.strings.extras;

import java.util.Scanner;

public class ExtraLexicographicalComparison {

    public static int compareStrings(String text1, String text2) {
        int length1 = text1.length();
        int length2 = text2.length();

        int minimumLength = Math.min(length1, length2);

        for (int i = 0; i < minimumLength; i++) {
            if (text1.charAt(i) < text2.charAt(i)) {
                return -1;
            } else if (text1.charAt(i) > text2.charAt(i)) {
                return 1;
            }
        }

        if (length1 < length2) {
            return -1;
        } else if (length1 > length2) {
            return 1;
        }

        return 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String text1 = scanner.nextLine();

        System.out.print("Enter second string: ");
        String text2 = scanner.nextLine();

        int result = compareStrings(text1, text2);

        if (result < 0) {
            System.out.println("\"" + text1
                    + "\" comes before \"" + text2
                    + "\" in lexicographical order.");
        } else if (result > 0) {
            System.out.println("\"" + text1
                    + "\" comes after \"" + text2
                    + "\" in lexicographical order.");
        } else {
            System.out.println("Both strings are equal.");
        }

        scanner.close();
    }
}