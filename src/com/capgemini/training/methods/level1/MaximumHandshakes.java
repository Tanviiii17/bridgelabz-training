package com.capgemini.training.methods.level1;

import java.util.Scanner;

public class MaximumHandshakes {

    public static long calculateHandshakes(int numberOfStudents) {
        long handshakes = ((long) numberOfStudents * (numberOfStudents - 1)) / 2;
        return handshakes;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();

        if (numberOfStudents < 0) {
            System.out.println("Number of students cannot be negative.");
        } else {
            long handshakes = calculateHandshakes(numberOfStudents);
            System.out.println("Maximum number of handshakes: " + handshakes);
        }

        scanner.close();
    }
}