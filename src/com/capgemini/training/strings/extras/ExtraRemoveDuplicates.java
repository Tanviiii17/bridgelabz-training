package com.capgemini.training.strings.extras;

import java.util.Scanner;

public class ExtraRemoveDuplicates {

    public static String removeDuplicates(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            boolean alreadyExists = false;

            for (int j = 0; j < result.length(); j++) {
                if (result.charAt(j) == character) {
                    alreadyExists = true;
                    break;
                }
            }

            if (!alreadyExists) {
                result += character;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        System.out.println("String after removing duplicates: "
                + removeDuplicates(text));

        scanner.close();
    }
}