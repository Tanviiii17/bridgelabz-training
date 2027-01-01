package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class StringPalindromeChecker {

    public static boolean checkPalindromeUsingLoop(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    public static boolean checkPalindromeUsingRecursion(
            String text, int start, int end) {

        if (start >= end) {
            return true;
        }

        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }

        return checkPalindromeUsingRecursion(text, start + 1, end - 1);
    }

    public static char[] reverseString(String text) {
        char[] reversed = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            reversed[i] = text.charAt(text.length() - 1 - i);
        }

        return reversed;
    }

    public static boolean checkPalindromeUsingArrays(String text) {
        char[] original = text.toCharArray();
        char[] reversed = reverseString(text);

        if (original.length != reversed.length) {
            return false;
        }

        for (int i = 0; i < original.length; i++) {
            if (original[i] != reversed[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a text: ");
        String text = scanner.nextLine();

        boolean loopResult = checkPalindromeUsingLoop(text);

        boolean recursionResult = checkPalindromeUsingRecursion(
                text, 0, text.length() - 1);

        boolean arrayResult = checkPalindromeUsingArrays(text);

        System.out.println("Using Loop: " + loopResult);
        System.out.println("Using Recursion: " + recursionResult);
        System.out.println("Using Character Arrays: " + arrayResult);

        scanner.close();
    }
}