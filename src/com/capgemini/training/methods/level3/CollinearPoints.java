package com.capgemini.training.methods.level3;

import java.util.Scanner;

public class CollinearPoints {

    public static boolean areCollinearUsingSlope(
            double x1, double y1,
            double x2, double y2,
            double x3, double y3) {

        double slopeABLeft = (y2 - y1) * (x3 - x2);
        double slopeABRight = (y3 - y2) * (x2 - x1);

        double slopeACLeft = (y3 - y1) * (x2 - x1);
        double slopeACRight = (y2 - y1) * (x3 - x1);

        double difference1 = slopeABLeft - slopeABRight;
        double difference2 = slopeACLeft - slopeACRight;

        return Math.abs(difference1) < 1e-9
                && Math.abs(difference2) < 1e-9;
    }

    public static double calculateTriangleArea(
            double x1, double y1,
            double x2, double y2,
            double x3, double y3) {

        double area = 0.5 * Math.abs(
                x1 * (y2 - y3)
                + x2 * (y3 - y1)
                + x3 * (y1 - y2));

        return area;
    }

    public static boolean areCollinearUsingArea(
            double x1, double y1,
            double x2, double y2,
            double x3, double y3) {

        double area = calculateTriangleArea(
                x1, y1, x2, y2, x3, y3);

        return area < 1e-9;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter coordinates of Point A:");
        System.out.print("x1: ");
        double x1 = scanner.nextDouble();
        System.out.print("y1: ");
        double y1 = scanner.nextDouble();

        System.out.println("Enter coordinates of Point B:");
        System.out.print("x2: ");
        double x2 = scanner.nextDouble();
        System.out.print("y2: ");
        double y2 = scanner.nextDouble();

        System.out.println("Enter coordinates of Point C:");
        System.out.print("x3: ");
        double x3 = scanner.nextDouble();
        System.out.print("y3: ");
        double y3 = scanner.nextDouble();

        boolean slopeResult = areCollinearUsingSlope(
                x1, y1, x2, y2, x3, y3);

        boolean areaResult = areCollinearUsingArea(
                x1, y1, x2, y2, x3, y3);

        double area = calculateTriangleArea(
                x1, y1, x2, y2, x3, y3);

        System.out.println("\nUsing Slope Method: "
                + (slopeResult ? "Collinear" : "Not Collinear"));

        System.out.println("Using Area Method: "
                + (areaResult ? "Collinear" : "Not Collinear"));

        System.out.println("Triangle Area: " + area);

        scanner.close();
    }
}