package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class StringComparison {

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

        System.out.print("Enter first string: ");
        String text1 = scanner.next();

        System.out.print("Enter second string: ");
        String text2 = scanner.next();

        boolean userDefinedResult = compareStrings(text1, text2);
        boolean builtInResult = text1.equals(text2);

        System.out.println("Comparison using charAt(): " + userDefinedResult);
        System.out.println("Comparison using equals(): " + builtInResult);

        System.out.println("Both results are same: "
                + (userDefinedResult == builtInResult));

        scanner.close();
    }
}