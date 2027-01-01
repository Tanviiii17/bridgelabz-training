package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class DeckOfCards {

    public static String[] initializeDeck() {
        String[] suits = {
            "Hearts", "Diamonds", "Clubs", "Spades"
        };

        String[] ranks = {
            "2", "3", "4", "5", "6", "7",
            "8", "9", "10", "Jack", "Queen",
            "King", "Ace"
        };

        int numberOfCards = suits.length * ranks.length;
        String[] deck = new String[numberOfCards];

        int index = 0;

        for (int i = 0; i < suits.length; i++) {
            for (int j = 0; j < ranks.length; j++) {
                deck[index] = ranks[j] + " of " + suits[i];
                index++;
            }
        }

        return deck;
    }

    public static String[] shuffleDeck(String[] deck) {
        int numberOfCards = deck.length;

        for (int i = 0; i < numberOfCards; i++) {
            int randomCardNumber =
                    i + (int) (Math.random() * (numberOfCards - i));

            String temporary = deck[i];
            deck[i] = deck[randomCardNumber];
            deck[randomCardNumber] = temporary;
        }

        return deck;
    }

    public static String[][] distributeCards(
            String[] deck, int numberOfCards, int numberOfPlayers) {

        if (numberOfPlayers <= 0 || numberOfCards <= 0
                || numberOfCards > deck.length
                || numberOfCards % numberOfPlayers != 0) {
            return new String[0][0];
        }

        int cardsPerPlayer = numberOfCards / numberOfPlayers;

        String[][] players = new String[numberOfPlayers][cardsPerPlayer];

        int index = 0;

        for (int i = 0; i < numberOfPlayers; i++) {
            for (int j = 0; j < cardsPerPlayer; j++) {
                players[i][j] = deck[index];
                index++;
            }
        }

        return players;
    }

    public static void displayPlayers(String[][] players) {
        for (int i = 0; i < players.length; i++) {
            System.out.println("\nPlayer " + (i + 1) + ":");

            for (int j = 0; j < players[i].length; j++) {
                System.out.println(players[i][j]);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] deck = initializeDeck();

        System.out.println("Total cards in deck: " + deck.length);

        deck = shuffleDeck(deck);

        System.out.print("Enter number of cards to distribute: ");
        int numberOfCards = scanner.nextInt();

        System.out.print("Enter number of players: ");
        int numberOfPlayers = scanner.nextInt();

        if (numberOfCards <= 0 || numberOfCards > deck.length
                || numberOfPlayers <= 0
                || numberOfCards % numberOfPlayers != 0) {

            System.out.println(
                    "Invalid distribution. Cards must be between 1 and 52 "
                    + "and divisible equally among players.");

            scanner.close();
            return;
        }

        String[][] players = distributeCards(
                deck, numberOfCards, numberOfPlayers);

        System.out.println("\nShuffled cards distributed successfully.");

        displayPlayers(players);

        scanner.close();
    }

}