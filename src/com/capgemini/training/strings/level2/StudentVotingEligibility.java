package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class StudentVotingEligibility {

    public static String[][] checkVotingEligibility(int[] ages) {
        String[][] results = new String[ages.length][2];

        for (int i = 0; i < ages.length; i++) {
            results[i][0] = String.valueOf(ages[i]);

            if (ages[i] >= 18) {
                results[i][1] = "True";
            } else {
                results[i][1] = "False";
            }
        }

        return results;
    }

    public static void displayResults(String[][] results) {
        System.out.printf("%-15s %-15s %-20s%n",
                "Student", "Age", "Can Vote");

        for (int i = 0; i < results.length; i++) {
            System.out.printf("%-15d %-15s %-20s%n",
                    i + 1, results[i][0], results[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] ages = new int[10];

        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = scanner.nextInt();
        }

        String[][] results = checkVotingEligibility(ages);

        System.out.println("\nVoting Eligibility Report:");
        displayResults(results);

        scanner.close();
    }
}