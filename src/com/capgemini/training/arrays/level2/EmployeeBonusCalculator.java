package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class EmployeeBonusCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final int EMPLOYEE_COUNT = 10;
        final double HIGH_BONUS_RATE = 0.05;
        final double LOW_BONUS_RATE = 0.02;
        final int SERVICE_THRESHOLD = 5;

        double[][] employeeData = new double[EMPLOYEE_COUNT][2];
        double[][] bonusData = new double[EMPLOYEE_COUNT][2];

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Take salary and years of service for each employee
        for (int i = 0; i < employeeData.length; i++) {

            System.out.println("Employee " + (i + 1));

            System.out.print("Enter salary: ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid salary. Enter again.");
                scanner.next();
                System.out.print("Enter salary: ");
            }

            double salary = scanner.nextDouble();

            while (salary <= 0 || Double.isInfinite(salary)) {
                System.out.println("Salary must be a positive number.");
                System.out.print("Enter salary: ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Invalid salary. Enter again.");
                    scanner.next();
                    System.out.print("Enter salary: ");
                }

                salary = scanner.nextDouble();
            }

            System.out.print("Enter years of service: ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid service years. Enter again.");
                scanner.next();
                System.out.print("Enter years of service: ");
            }

            double serviceYears = scanner.nextDouble();

            while (serviceYears < 0 || Double.isInfinite(serviceYears)) {
                System.out.println("Service years cannot be negative.");
                System.out.print("Enter years of service: ");

                while (!scanner.hasNextDouble()) {
                    System.out.println("Invalid service years. Enter again.");
                    scanner.next();
                    System.out.print("Enter years of service: ");
                }

                serviceYears = scanner.nextDouble();
            }

            employeeData[i][0] = salary;
            employeeData[i][1] = serviceYears;
        }

        // Calculate bonus and new salary for each employee
        for (int i = 0; i < employeeData.length; i++) {

            double salary = employeeData[i][0];
            double serviceYears = employeeData[i][1];

            double bonusRate;

            if (serviceYears > SERVICE_THRESHOLD) {
                bonusRate = HIGH_BONUS_RATE;
            } else {
                bonusRate = LOW_BONUS_RATE;
            }

            double bonus = salary * bonusRate;
            double newSalary = salary + bonus;

            bonusData[i][0] = bonus;
            bonusData[i][1] = newSalary;

            totalBonus += bonus;
            totalOldSalary += salary;
            totalNewSalary += newSalary;
        }

        // Display employee bonus details
        System.out.println("\nEmployee Bonus Details");

        for (int i = 0; i < employeeData.length; i++) {

            System.out.println("\nEmployee " + (i + 1));
            System.out.println("Old Salary: " + employeeData[i][0]);
            System.out.println("Years of Service: " + employeeData[i][1]);
            System.out.println("Bonus: " + bonusData[i][0]);
            System.out.println("New Salary: " + bonusData[i][1]);
        }

        // Display total calculations
        System.out.println("\nTotal Bonus Payout: " + totalBonus);
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total New Salary: " + totalNewSalary);

        scanner.close();
    }
}