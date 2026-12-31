package com.capgemini.training.methods.level2;

import java.util.Scanner;

public class Quadratic {

    public static double[] findRoots(double a, double b, double c) {
        if (a == 0) {
            return new double[0];
        }

        double delta = Math.pow(b, 2) - (4 * a * c);

        if (delta > 0) {
            double root1 = (-b + Math.sqrt(delta)) / (2 * a);
            double root2 = (-b - Math.sqrt(delta)) / (2 * a);

            return new double[]{root1, root2};
        } else if (delta == 0) {
            double root = -b / (2 * a);

            return new double[]{root};
        } else {
            return new double[0];
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        double a = scanner.nextDouble();

        System.out.print("Enter value of b: ");
        double b = scanner.nextDouble();

        System.out.print("Enter value of c: ");
        double c = scanner.nextDouble();

        if (a == 0) {
            System.out.println("The equation is not quadratic.");
        } else {
            double[] roots = findRoots(a, b, c);

            if (roots.length == 2) {
                System.out.println("First root: " + roots[0]);
                System.out.println("Second root: " + roots[1]);
            } else if (roots.length == 1) {
                System.out.println("One repeated root: " + roots[0]);
            } else {
                System.out.println("No real roots exist.");
            }
        }

        scanner.close();
    }
}