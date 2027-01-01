package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class StudentScorecard {

    public static int[][] generateStudentScores(int numberOfStudents) {
        int[][] scores = new int[numberOfStudents][3];

        for (int i = 0; i < numberOfStudents; i++) {
            for (int j = 0; j < 3; j++) {
                scores[i][j] = (int) (Math.random() * 90) + 10;
            }
        }

        return scores;
    }

    public static double[][] calculateResults(int[][] scores) {
        double[][] results = new double[scores.length][3];

        for (int i = 0; i < scores.length; i++) {
            int total = scores[i][0] + scores[i][1] + scores[i][2];

            double average = (double) total / 3;
            double percentage = (double) total / 300 * 100;

            results[i][0] = Math.round(total * 100.0) / 100.0;
            results[i][1] = Math.round(average * 100.0) / 100.0;
            results[i][2] = Math.round(percentage * 100.0) / 100.0;
        }

        return results;
    }

    public static String[][] calculateGrades(double[][] results) {
        String[][] grades = new String[results.length][1];

        for (int i = 0; i < results.length; i++) {
            double percentage = results[i][2];

            if (percentage >= 80) {
                grades[i][0] = "A";
            } else if (percentage >= 70) {
                grades[i][0] = "B";
            } else if (percentage >= 60) {
                grades[i][0] = "C";
            } else if (percentage >= 50) {
                grades[i][0] = "D";
            } else if (percentage >= 40) {
                grades[i][0] = "E";
            } else {
                grades[i][0] = "R";
            }
        }

        return grades;
    }

    public static void displayScorecard(
            int[][] scores, double[][] results, String[][] grades) {

        System.out.println("\nStudent Scorecard");

        System.out.printf("%-10s %-10s %-10s %-10s %-10s %-10s %-12s %-10s%n",
                "Student", "Physics", "Chemistry", "Maths",
                "Total", "Average", "Percentage", "Grade");

        for (int i = 0; i < scores.length; i++) {
            System.out.printf(
                    "%-10d %-10d %-10d %-10d %-10.0f %-10.2f %-12.2f %-10s%n",
                    i + 1,
                    scores[i][0],
                    scores[i][1],
                    scores[i][2],
                    results[i][0],
                    results[i][1],
                    results[i][2],
                    grades[i][0]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();

        if (numberOfStudents <= 0) {
            System.out.println("Please enter a positive number of students.");
            scanner.close();
            return;
        }

        int[][] scores = generateStudentScores(numberOfStudents);

        double[][] results = calculateResults(scores);

        String[][] grades = calculateGrades(results);

        displayScorecard(scores, results, grades);

        scanner.close();
    }
}