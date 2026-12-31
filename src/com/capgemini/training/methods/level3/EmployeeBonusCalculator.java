package com.capgemini.training.methods.level3;

public class EmployeeBonusCalculator {

    public static double[][] generateEmployeeDetails(int size) {
        double[][] employees = new double[size][2];

        for (int i = 0; i < size; i++) {
            int salary = (int) (Math.random() * 90000) + 10000;
            int serviceYears = (int) (Math.random() * 10) + 1;

            employees[i][0] = salary;
            employees[i][1] = serviceYears;
        }

        return employees;
    }

    public static double[][] calculateBonusAndNewSalary(double[][] employees) {
        double[][] updatedEmployees = new double[employees.length][2];

        for (int i = 0; i < employees.length; i++) {
            double oldSalary = employees[i][0];
            double serviceYears = employees[i][1];

            double bonusRate;

            if (serviceYears > 5) {
                bonusRate = 0.05;
            } else {
                bonusRate = 0.02;
            }

            double bonus = oldSalary * bonusRate;
            double newSalary = oldSalary + bonus;

            updatedEmployees[i][0] = newSalary;
            updatedEmployees[i][1] = bonus;
        }

        return updatedEmployees;
    }

    public static void displayEmployeeReport(
            double[][] employees, double[][] updatedEmployees) {

        double totalOldSalary = 0;
        double totalNewSalary = 0;
        double totalBonus = 0;

        System.out.printf("%-10s %-15s %-15s %-15s %-15s%n",
                "Employee", "Old Salary", "Service Years",
                "Bonus", "New Salary");

        for (int i = 0; i < employees.length; i++) {
            double oldSalary = employees[i][0];
            double serviceYears = employees[i][1];
            double newSalary = updatedEmployees[i][0];
            double bonus = updatedEmployees[i][1];

            totalOldSalary += oldSalary;
            totalNewSalary += newSalary;
            totalBonus += bonus;

            System.out.printf("%-10d %-15.2f %-15.0f %-15.2f %-15.2f%n",
                    i + 1, oldSalary, serviceYears, bonus, newSalary);
        }

        System.out.println("\nTotal Old Salary: " + totalOldSalary);
        System.out.println("Total New Salary: " + totalNewSalary);
        System.out.println("Total Bonus Amount: " + totalBonus);
    }

    public static void main(String[] args) {
        int numberOfEmployees = 10;

        double[][] employees = generateEmployeeDetails(numberOfEmployees);

        double[][] updatedEmployees = calculateBonusAndNewSalary(employees);

        displayEmployeeReport(employees, updatedEmployees);
    }
}