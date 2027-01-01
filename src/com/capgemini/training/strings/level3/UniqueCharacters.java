package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class UniqueCharacters {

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

    public static char[] findUniqueCharacters(String text) {
        int textLength = findStringLength(text);
        char[] temporary = new char[textLength];
        int count = 0;

        for (int i = 0; i < textLength; i++) {
            boolean isUnique = true;

            for (int j = 0; j < i; j++) {
                if (text.charAt(i) == text.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                temporary[count] = text.charAt(i);
                count++;
            }
        }

        char[] uniqueCharacters = new char[count];

        for (int i = 0; i < count; i++) {
            uniqueCharacters[i] = temporary[i];
        }

        return uniqueCharacters;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        char[] uniqueCharacters = findUniqueCharacters(text);

        System.out.println("Unique characters:");

        for (char character : uniqueCharacters) {
            System.out.print(character + " ");
        }

        scanner.close();
    }
}