package com.capgemini.training.strings.extras;

import java.util.Scanner;

public class ExtraSubstringOccurrences {

    public static int countOccurrences(String text, String substring) {
        if (substring.isEmpty()) {
            return 0;
        }

        int count = 0;

        for (int i = 0; i <= text.length() - substring.length(); i++) {
            boolean matches = true;

            for (int j = 0; j < substring.length(); j++) {
                if (text.charAt(i + j) != substring.charAt(j)) {
                    matches = false;
                    break;
                }
            }

            if (matches) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the main string: ");
        String text = scanner.nextLine();

        System.out.print("Enter the substring: ");
        String substring = scanner.nextLine();

        int result = countOccurrences(text, substring);

        System.out.println("Number of occurrences: " + result);

        scanner.close();
    }
}