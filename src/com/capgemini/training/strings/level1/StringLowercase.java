package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class StringLowercase {

    public static String convertToLowercase(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);

            if (character >= 'A' && character <= 'Z') {
                character = (char) (character + 32);
            }

            result += character;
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

        System.out.print("Enter complete text: ");
        String text = scanner.nextLine();

        String userDefinedResult = convertToLowercase(text);
        String builtInResult = text.toLowerCase();

        System.out.println("User-defined lowercase: " + userDefinedResult);
        System.out.println("Built-in lowercase: " + builtInResult);

        boolean result = compareStrings(userDefinedResult, builtInResult);

        System.out.println("Both results are same: " + result);

        scanner.close();
    }
}