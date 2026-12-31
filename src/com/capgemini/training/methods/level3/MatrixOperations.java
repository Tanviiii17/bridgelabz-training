package com.capgemini.training.methods.level3;

public class MatrixOperations {

    public static int[][] createRandomMatrix(int rows, int columns) {
        int[][] matrix = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = (int) (Math.random() * 10);
            }
        }

        return matrix;
    }

    public static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
        int rows = matrix1.length;
        int columns = matrix1[0].length;

        if (rows != matrix2.length || columns != matrix2[0].length) {
            return new int[0][0];
        }

        int[][] result = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }

        return result;
    }

    public static int[][] subtractMatrices(int[][] matrix1, int[][] matrix2) {
        int rows = matrix1.length;
        int columns = matrix1[0].length;

        if (rows != matrix2.length || columns != matrix2[0].length) {
            return new int[0][0];
        }

        int[][] result = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result[i][j] = matrix1[i][j] - matrix2[i][j];
            }
        }

        return result;
    }

    public static int[][] multiplyMatrices(int[][] matrix1, int[][] matrix2) {
        int rows1 = matrix1.length;
        int columns1 = matrix1[0].length;
        int rows2 = matrix2.length;
        int columns2 = matrix2[0].length;

        if (columns1 != rows2) {
            return new int[0][0];
        }

        int[][] result = new int[rows1][columns2];

        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < columns2; j++) {
                for (int k = 0; k < columns1; k++) {
                    result[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }

        return result;
    }

    public static int[][] transposeMatrix(int[][] matrix) {
        int rows = matrix.length;
        int columns = matrix[0].length;

        int[][] transpose = new int[columns][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }

        return transpose;
    }

    public static int findDeterminant2x2(int[][] matrix) {
        int determinant =
                matrix[0][0] * matrix[1][1]
                - matrix[0][1] * matrix[1][0];

        return determinant;
    }

    public static int findDeterminant3x3(int[][] matrix) {
        int determinant =
                matrix[0][0] * (
                        matrix[1][1] * matrix[2][2]
                        - matrix[1][2] * matrix[2][1])
                - matrix[0][1] * (
                        matrix[1][0] * matrix[2][2]
                        - matrix[1][2] * matrix[2][0])
                + matrix[0][2] * (
                        matrix[1][0] * matrix[2][1]
                        - matrix[1][1] * matrix[2][0]);

        return determinant;
    }

    public static double[][] findInverse2x2(int[][] matrix) {
        int determinant = findDeterminant2x2(matrix);

        if (determinant == 0) {
            return new double[0][0];
        }

        double[][] inverse = new double[2][2];

        inverse[0][0] = (double) matrix[1][1] / determinant;
        inverse[0][1] = (double) -matrix[0][1] / determinant;
        inverse[1][0] = (double) -matrix[1][0] / determinant;
        inverse[1][1] = (double) matrix[0][0] / determinant;

        return inverse;
    }

    public static double[][] findInverse3x3(int[][] matrix) {
        int determinant = findDeterminant3x3(matrix);

        if (determinant == 0) {
            return new double[0][0];
        }

        double[][] inverse = new double[3][3];

        int[][] cofactors = new int[3][3];

        cofactors[0][0] =
                matrix[1][1] * matrix[2][2]
                - matrix[1][2] * matrix[2][1];

        cofactors[0][1] =
                -(matrix[1][0] * matrix[2][2]
                - matrix[1][2] * matrix[2][0]);

        cofactors[0][2] =
                matrix[1][0] * matrix[2][1]
                - matrix[1][1] * matrix[2][0];

        cofactors[1][0] =
                -(matrix[0][1] * matrix[2][2]
                - matrix[0][2] * matrix[2][1]);

        cofactors[1][1] =
                matrix[0][0] * matrix[2][2]
                - matrix[0][2] * matrix[2][0];

        cofactors[1][2] =
                -(matrix[0][0] * matrix[2][1]
                - matrix[0][1] * matrix[2][0]);

        cofactors[2][0] =
                matrix[0][1] * matrix[1][2]
                - matrix[0][2] * matrix[1][1];

        cofactors[2][1] =
                -(matrix[0][0] * matrix[1][2]
                - matrix[0][2] * matrix[1][0]);

        cofactors[2][2] =
                matrix[0][0] * matrix[1][1]
                - matrix[0][1] * matrix[1][0];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                inverse[i][j] = (double) cofactors[j][i] / determinant;
            }
        }

        return inverse;
    }

    public static void displayMatrix(int[][] matrix) {
        if (matrix.length == 0) {
            System.out.println("Operation not possible.");
            return;
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%5d", matrix[i][j]);
            }

            System.out.println();
        }
    }

    public static void displayMatrix(double[][] matrix) {
        if (matrix.length == 0) {
            System.out.println("Inverse does not exist because determinant is zero.");
            return;
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%10.3f", matrix[i][j]);
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] matrixA = createRandomMatrix(3, 3);
        int[][] matrixB = createRandomMatrix(3, 3);

        System.out.println("Matrix A:");
        displayMatrix(matrixA);

        System.out.println("\nMatrix B:");
        displayMatrix(matrixB);

        System.out.println("\nMatrix Addition:");
        int[][] addition = addMatrices(matrixA, matrixB);
        displayMatrix(addition);

        System.out.println("\nMatrix Subtraction:");
        int[][] subtraction = subtractMatrices(matrixA, matrixB);
        displayMatrix(subtraction);

        System.out.println("\nMatrix Multiplication:");
        int[][] multiplication = multiplyMatrices(matrixA, matrixB);
        displayMatrix(multiplication);

        System.out.println("\nTranspose of Matrix A:");
        int[][] transpose = transposeMatrix(matrixA);
        displayMatrix(transpose);

        System.out.println("\nDeterminant of Matrix A:");
        int determinant3x3 = findDeterminant3x3(matrixA);
        System.out.println(determinant3x3);

        System.out.println("\nInverse of Matrix A:");
        double[][] inverse3x3 = findInverse3x3(matrixA);
        displayMatrix(inverse3x3);

        int[][] matrix2x2 = createRandomMatrix(2, 2);

        System.out.println("\nRandom 2x2 Matrix:");
        displayMatrix(matrix2x2);

        System.out.println("\nDeterminant of 2x2 Matrix:");
        int determinant2x2 = findDeterminant2x2(matrix2x2);
        System.out.println(determinant2x2);

        System.out.println("\nInverse of 2x2 Matrix:");
        double[][] inverse2x2 = findInverse2x2(matrix2x2);
        displayMatrix(inverse2x2);
    }
}