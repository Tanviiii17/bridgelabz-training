package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class YoungestTallestFriend {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int FRIEND_COUNT = 3;

        int[] ages = new int[FRIEND_COUNT];
        double[] heights = new double[FRIEND_COUNT];

        String[] friendNames = {"Amar", "Akbar", "Anthony"};

        int youngestIndex = 0;
        int tallestIndex = 0;

        // Take age and height of all three friends
        for (int i = 0; i < ages.length; i++) {

            System.out.println("\nEnter details of " + friendNames[i]);

            System.out.print("Enter age: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid age. Enter again.");
                scanner.next();
                System.out.print("Enter age: ");
            }

            ages[i] = scanner.nextInt();

            while (ages[i] <= 0) {
                System.out.println("Age must be positive.");
                System.out.print("Enter age: ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid age. Enter again.");
                    scanner.next();
                    System.out.print("Enter age: ");
                }

                ages[i] = scanner.nextInt();
            }

            System.out.print("Enter height: ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid height. Enter again.");
                scanner.next();
                System.out.print("Enter height: ");
            }

            heights[i] = scanner.nextDouble();

            while (heights[i] <= 0 || Double.isInfinite(heights[i])) {
                System.out.println("Height must be positive.");
                System.out.print("Enter height: ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Invalid height. Enter again.");
                    scanner.next();
                    System.out.print("Enter height: ");
                }

                heights[i] = scanner.nextDouble();
            }
        }

        // Find youngest and tallest friend
        for (int i = 1; i < ages.length; i++) {

            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }

            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        // Display results
        System.out.println("\nYoungest Friend: " + friendNames[youngestIndex]);
        System.out.println("Age: " + ages[youngestIndex]);

        System.out.println("\nTallest Friend: " + friendNames[tallestIndex]);
        System.out.println("Height: " + heights[tallestIndex]);

        scanner.close();
    }
}