package com.capgemini.training.methods.level1;

import java.util.Scanner;

public class HandshakesUsingCombination {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();

        if (numberOfStudents < 0) {
            System.out.println("Number of students cannot be negative.");
        } else {
            long handshakes = ((long) numberOfStudents * (numberOfStudents - 1)) / 2;

            System.out.println("Number of possible handshakes: " + handshakes);
        }

        scanner.close();
    }
}