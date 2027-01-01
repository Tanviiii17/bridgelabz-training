package com.capgemini.training.builtinfunctions.logicbuilding;

import java.util.Scanner;

public class NumberGuessingGame {

    public static int generateNumber() {
        return (int) (Math.random() * 100) + 1;
    }

    public static String checkGuess(int guess, int number) {
        if (guess < number) {
            return "low";
        } else if (guess > number) {
            return "high";
        } else {
            return "correct";
        }
    }

    public static void playGame(Scanner scanner) {
        int number = generateNumber();
        int attempts = 0;

        while (true) {
            System.out.print("Guess a number between 1 and 100: ");
            int guess = scanner.nextInt();

            if (guess < 1 || guess > 100) {
                System.out.println("Enter a number between 1 and 100.");
                continue;
            }

            attempts++;

            String result = checkGuess(guess, number);

            if (result.equals("low")) {
                System.out.println("Your guess is too low.");
            } else if (result.equals("high")) {
                System.out.println("Your guess is too high.");
            } else {
                System.out.println("Correct! You guessed the number.");
                System.out.println("Total attempts: " + attempts);
                break;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        playGame(scanner);

        scanner.close();
    }
}