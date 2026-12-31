package com.capgemini.training.methods.level3;

import java.util.Scanner;

public class EuclideanDistanceAndLine {

    public static double calculateDistance(double x1, double y1, double x2, double y2) {
        double distance = Math.sqrt(
                Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));

        return distance;
    }

    public static double[] findLineEquation(double x1, double y1, double x2, double y2) {
        if (x2 == x1) {
            return new double[]{Double.POSITIVE_INFINITY, x1};
        }

        double slope = (y2 - y1) / (x2 - x1);
        double intercept = y1 - slope * x1;

        return new double[]{slope, intercept};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter x1: ");
        double x1 = scanner.nextDouble();

        System.out.print("Enter y1: ");
        double y1 = scanner.nextDouble();

        System.out.print("Enter x2: ");
        double x2 = scanner.nextDouble();

        System.out.print("Enter y2: ");
        double y2 = scanner.nextDouble();

        double distance = calculateDistance(x1, y1, x2, y2);
        double[] equation = findLineEquation(x1, y1, x2, y2);

        System.out.println("Euclidean Distance: " + distance);

        if (Double.isInfinite(equation[0])) {
            System.out.println("Line Equation: x = " + equation[1]);
        } else {
            System.out.println("Slope: " + equation[0]);
            System.out.println("Y-Intercept: " + equation[1]);

            System.out.println("Line Equation: y = "
                    + equation[0] + "x + " + equation[1]);
        }

        scanner.close();
    }
}