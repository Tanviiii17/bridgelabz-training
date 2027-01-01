package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class StringTrimWithoutTrim {

    public static int[] findTrimIndexes(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start < text.length() && text.charAt(start) == ' ') {
            start++;
        }

        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end + 1};
    }

    public static String createTrimmedString(String text, int start, int end) {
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

        System.out.print("Enter text with leading and trailing spaces: ");
        String text = scanner.nextLine();

        int[] indexes = findTrimIndexes(text);

        String userDefinedResult = createTrimmedString(
                text, indexes[0], indexes[1]);

        String builtInResult = text.trim();

        System.out.println("User-defined trimmed text: [" + userDefinedResult + "]");
        System.out.println("Built-in trimmed text: [" + builtInResult + "]");

        boolean result = compareStrings(userDefinedResult, builtInResult);

        System.out.println("Both results are same: " + result);

        scanner.close();
    }
}