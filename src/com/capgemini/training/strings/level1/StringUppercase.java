package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class StringUppercase {

    public static String convertToUppercase(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);

            if (character >= 'a' && character <= 'z') {
                character = (char) (character - 32);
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

        String userDefinedResult = convertToUppercase(text);
        String builtInResult = text.toUpperCase();

        System.out.println("User-defined uppercase: " + userDefinedResult);
        System.out.println("Built-in uppercase: " + builtInResult);

        boolean result = compareStrings(userDefinedResult, builtInResult);

        System.out.println("Both results are same: " + result);

        scanner.close();
    }
}