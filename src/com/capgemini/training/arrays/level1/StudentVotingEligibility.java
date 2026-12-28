package com.capgemini.training.arrays.level1;

import java.util.Scanner;

public class StudentVotingEligibility {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int STUDENT_COUNT = 10;
        final int VOTING_AGE = 18;

        int[] ages = new int[STUDENT_COUNT];

        // Take age input for all students
        for (int i = 0; i < ages.length; i++) {

            System.out.print("Enter age of student " + (i + 1) + ": ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a valid integer age.");
                scanner.next();
                System.out.print("Enter age of student " + (i + 1) + ": ");
            }

            ages[i] = scanner.nextInt();
        }

        // Check voting eligibility of each student
        for (int i = 0; i < ages.length; i++) {

            if (ages[i] < 0) {
                System.out.println("Student " + (i + 1) + ": Invalid age");
            } else if (ages[i] >= VOTING_AGE) {
                System.out.println("Student with age " + ages[i] + " can vote.");
            } else {
                System.out.println("Student with age " + ages[i] + " cannot vote.");
            }
        }

        scanner.close();
    }
}