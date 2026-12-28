package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class StudentGradeCalculator2D {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int SUBJECT_COUNT = 3;
        final double MAX_MARKS = 100.0;

        String[] subjects = {"Physics", "Chemistry", "Mathematics"};

        // Take number of students
        System.out.print("Enter number of students: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Enter an integer.");
            scanner.next();
            System.out.print("Enter number of students: ");
        }

        int studentCount = scanner.nextInt();

        while (studentCount <= 0) {
            System.out.println("Number of students must be positive.");
            System.out.print("Enter number of students: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter an integer.");
                scanner.next();
                System.out.print("Enter number of students: ");
            }

            studentCount = scanner.nextInt();
        }

        // Create 2D marks array and result arrays
        double[][] marks = new double[studentCount][SUBJECT_COUNT];

        double[] percentages = new double[studentCount];

        String[] grades = new String[studentCount];

        // Take marks of each student
        for (int i = 0; i < marks.length; i++) {

            System.out.println("\nStudent " + (i + 1));

            for (int j = 0; j < marks[i].length; j++) {

                System.out.print("Enter " + subjects[j] + " marks: ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Invalid marks. Enter again.");
                    scanner.next();
                    System.out.print("Enter " + subjects[j] + " marks: ");
                }

                double subjectMarks = scanner.nextDouble();

                while (subjectMarks < 0 || subjectMarks > MAX_MARKS
                        || Double.isInfinite(subjectMarks)
                        || Double.isNaN(subjectMarks)) {

                    System.out.println("Marks must be between 0 and 100.");
                    System.out.print("Enter " + subjects[j] + " marks: ");

                    while (!scanner.hasNextDouble()) {
                        System.out.println("Invalid marks. Enter again.");
                        scanner.next();
                        System.out.print("Enter " + subjects[j] + " marks: ");
                    }

                    subjectMarks = scanner.nextDouble();
                }

                marks[i][j] = subjectMarks;
            }
        }

        // Calculate percentage and grade for each student
        for (int i = 0; i < marks.length; i++) {

            double totalMarks = 0;

            for (int j = 0; j < marks[i].length; j++) {
                totalMarks += marks[i][j];
            }

            percentages[i] = totalMarks / SUBJECT_COUNT;

            if (percentages[i] >= 90) {
                grades[i] = "A+";
            } else if (percentages[i] >= 80) {
                grades[i] = "A";
            } else if (percentages[i] >= 70) {
                grades[i] = "B";
            } else if (percentages[i] >= 60) {
                grades[i] = "C";
            } else if (percentages[i] >= 50) {
                grades[i] = "D";
            } else {
                grades[i] = "F";
            }
        }

        // Display student results
        System.out.println("\nStudent Results");

        for (int i = 0; i < marks.length; i++) {

            System.out.println("\nStudent " + (i + 1));

            for (int j = 0; j < marks[i].length; j++) {
                System.out.println(subjects[j] + ": " + marks[i][j]);
            }

            System.out.printf("Percentage: %.2f%%%n", percentages[i]);
            System.out.println("Grade: " + grades[i]);
        }

        scanner.close();
    }
}