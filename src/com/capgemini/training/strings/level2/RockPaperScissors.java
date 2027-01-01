package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class RockPaperScissors {

    public static String getComputerChoice() {
        int choice = (int) (Math.random() * 3);

        if (choice == 0) {
            return "Rock";
        } else if (choice == 1) {
            return "Paper";
        } else {
            return "Scissors";
        }
    }

    public static String findWinner(String player, String computer) {
        if (player.equals(computer)) {
            return "Draw";
        }

        if (player.equals("Rock") && computer.equals("Scissors")
                || player.equals("Paper") && computer.equals("Rock")
                || player.equals("Scissors") && computer.equals("Paper")) {
            return "Player";
        }

        return "Computer";
    }

    public static String[][] calculateStatistics(
            int playerWins, int computerWins, int draws, int totalGames) {

        double playerPercentage = (double) playerWins / totalGames * 100;
        double computerPercentage = (double) computerWins / totalGames * 100;

        String[][] statistics = new String[3][2];

        statistics[0][0] = "Player Wins";
        statistics[0][1] = String.valueOf(playerWins);

        statistics[1][0] = "Computer Wins";
        statistics[1][1] = String.valueOf(computerWins);

        statistics[2][0] = "Draws";
        statistics[2][1] = String.valueOf(draws);

        String[][] results = new String[5][2];

        results[0][0] = statistics[0][0];
        results[0][1] = statistics[0][1];

        results[1][0] = statistics[1][0];
        results[1][1] = statistics[1][1];

        results[2][0] = statistics[2][0];
        results[2][1] = statistics[2][1];

        results[3][0] = "Player Win %";
        results[3][1] = String.format("%.2f%%", playerPercentage);

        results[4][0] = "Computer Win %";
        results[4][1] = String.format("%.2f%%", computerPercentage);

        return results;
    }

    public static void displayResults(
            String[][] gameResults, String[][] statistics) {

        System.out.println("\nGame Results:");

        System.out.printf("%-10s %-15s %-15s %-15s%n",
                "Game", "Player", "Computer", "Winner");

        for (int i = 0; i < gameResults.length; i++) {
            System.out.printf("%-10d %-15s %-15s %-15s%n",
                    i + 1,
                    gameResults[i][0],
                    gameResults[i][1],
                    gameResults[i][2]);
        }

        System.out.println("\nWinning Statistics:");

        System.out.printf("%-20s %-15s%n", "Category", "Result");

        for (int i = 0; i < statistics.length; i++) {
            System.out.printf("%-20s %-15s%n",
                    statistics[i][0], statistics[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int numberOfGames = scanner.nextInt();

        if (numberOfGames <= 0) {
            System.out.println("Please enter a positive number of games.");
            scanner.close();
            return;
        }

        scanner.nextLine();

        String[][] gameResults = new String[numberOfGames][3];

        int playerWins = 0;
        int computerWins = 0;
        int draws = 0;

        for (int i = 0; i < numberOfGames; i++) {
            System.out.println("\nGame " + (i + 1));
            System.out.print("Enter Rock, Paper or Scissors: ");

            String playerChoice = scanner.nextLine().trim();

            if (playerChoice.equalsIgnoreCase("rock")) {
                playerChoice = "Rock";
            } else if (playerChoice.equalsIgnoreCase("paper")) {
                playerChoice = "Paper";
            } else if (playerChoice.equalsIgnoreCase("scissors")) {
                playerChoice = "Scissors";
            } else {
                System.out.println("Invalid choice. Try this game again.");
                i--;
                continue;
            }

            String computerChoice = getComputerChoice();

            String winner = findWinner(playerChoice, computerChoice);

            if (winner.equals("Player")) {
                playerWins++;
            } else if (winner.equals("Computer")) {
                computerWins++;
            } else {
                draws++;
            }

            gameResults[i][0] = playerChoice;
            gameResults[i][1] = computerChoice;
            gameResults[i][2] = winner;

            System.out.println("Computer chose: " + computerChoice);
            System.out.println("Winner: " + winner);
        }

        String[][] statistics = calculateStatistics(
                playerWins, computerWins, draws, numberOfGames);

        displayResults(gameResults, statistics);

        scanner.close();
    }
}