package com.capgemini.training.strings.extras;

import java.util.Scanner;

public class ExtraVowelConsonantCount {

    public static int[] countVowelsAndConsonants(String text) {
        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < text.length(); i++) {
            char character = Character.toLowerCase(text.charAt(i));

            if (character >= 'a' && character <= 'z') {
                if (character == 'a' || character == 'e'
                        || character == 'i' || character == 'o'
                        || character == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        return new int[]{vowels, consonants};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        int[] result = countVowelsAndConsonants(text);

        System.out.println("Vowels: " + result[0]);
        System.out.println("Consonants: " + result[1]);

        scanner.close();
    }
}