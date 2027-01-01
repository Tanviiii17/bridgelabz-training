package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class SubstringComparison {

    public static String createSubstring(String text, int start, int end) {
        String result = "";

        for (int i = start; i < end; i++) {
            result += text.charAt(i);
        }

        return result;
    }

    public static boolean compareStrings(String text1, String text2) {
        if (text1.length() != text2.length()) {
            return false;
        }

        for (int i = 0; i < text1.length(); i++) {
            if (text1.charAt(i) != text2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.next();

        System.out.print("Enter starting index: ");
        int start = scanner.nextInt();

        System.out.print("Enter ending index: ");
        int end = scanner.nextInt();

        if (start < 0 || end > text.length() || start > end) {
            System.out.println("Invalid substring indexes.");
        } else {
            String userDefinedSubstring = createSubstring(text, start, end);
            String builtInSubstring = text.substring(start, end);

            System.out.println("Substring using charAt(): " + userDefinedSubstring);
            System.out.println("Substring using substring(): " + builtInSubstring);

            System.out.println("Both substrings are same: "
                    + compareStrings(userDefinedSubstring, builtInSubstring));
        }

        scanner.close();
    }
}