package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class StringToCharacterArray {

    public static char[] convertToCharacterArray(String text) {
        char[] characters = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            characters[i] = text.charAt(i);
        }

        return characters;
    }

    public static boolean compareArrays(char[] array1, char[] array2) {
        if (array1.length != array2.length) {
            return false;
        }

        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.next();

        char[] userDefinedArray = convertToCharacterArray(text);
        char[] builtInArray = text.toCharArray();

        System.out.println("User-defined character array:");

        for (char character : userDefinedArray) {
            System.out.print(character + " ");
        }

        System.out.println("\nBuilt-in character array:");

        for (char character : builtInArray) {
            System.out.print(character + " ");
        }

        boolean result = compareArrays(userDefinedArray, builtInArray);

        System.out.println("\nBoth arrays are same: " + result);

        scanner.close();
    }
}