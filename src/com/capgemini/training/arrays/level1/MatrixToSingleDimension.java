package com.capgemini.training.arrays.level1;

import java.util.Scanner;

public class MatrixToSingleDimension {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take matrix dimensions
        System.out.print("Enter number of rows: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Enter an integer.");
            scanner.next();
            System.out.print("Enter number of rows: ");
        }

        int rows = scanner.nextInt();

        while (rows <= 0) {
            System.out.println("Rows must be greater than zero.");
            System.out.print("Enter number of rows: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter an integer.");
                scanner.next();
                System.out.print("Enter number of rows: ");
            }

            rows = scanner.nextInt();
        }

        System.out.print("Enter number of columns: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Enter an integer.");
            scanner.next();
            System.out.print("Enter number of columns: ");
        }

        int columns = scanner.nextInt();

        while (columns <= 0) {
            System.out.println("Columns must be greater than zero.");
            System.out.print("Enter number of columns: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter an integer.");
                scanner.next();
                System.out.print("Enter number of columns: ");
            }

            columns = scanner.nextInt();
        }

        // Check whether array size is within integer limits
        long totalElements = (long) rows * columns;

        if (totalElements > Integer.MAX_VALUE) {
            System.out.println("Matrix dimensions are too large.");
            scanner.close();
            return;
        }

        // Create 2D and 1D arrays
        int[][] matrix = new int[rows][columns];
        int[] singleArray = new int[(int) totalElements];

        // Take matrix elements as input
        System.out.println("Enter matrix elements:");

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {

                System.out.print("Enter element [" + i + "][" + j + "]: ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Enter an integer.");
                    scanner.next();
                    System.out.print("Enter element [" + i + "][" + j + "]: ");
                }

                matrix[i][j] = scanner.nextInt();
            }
        }

        // Copy 2D array elements into 1D array
        int index = 0;

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {

                singleArray[index] = matrix[i][j];
                index++;
            }
        }

        // Display original matrix
        System.out.println("Original 2D Matrix:");

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }

        // Display converted 1D array
        System.out.println("Converted 1D Array:");

        for (int i = 0; i < singleArray.length; i++) {
            System.out.print(singleArray[i] + " ");
        }

        System.out.println();

        scanner.close();
    }
}