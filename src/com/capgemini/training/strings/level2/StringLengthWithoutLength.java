package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class StringLengthWithoutLength {

    public static int findStringLength(String text) {
        int count = 0;

        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException exception) {
            return count;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.next();

        int userDefinedLength = findStringLength(text);
        int builtInLength = text.length();

        System.out.println("Length using user-defined method: " + userDefinedLength);
        System.out.println("Length using length(): " + builtInLength);
        System.out.println("Both results are same: "
                + (userDefinedLength == builtInLength));

        scanner.close();
    }
}