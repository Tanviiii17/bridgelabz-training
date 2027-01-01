package com.capgemini.training.builtinfunctions.datetime;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class DateComparison {

    public static void compareDates(LocalDate date1, LocalDate date2) {
        if (date1.isBefore(date2)) {
            System.out.println("First date is before the second date.");
        }

        if (date1.isAfter(date2)) {
            System.out.println("First date is after the second date.");
        }

        if (date1.isEqual(date2)) {
            System.out.println("Both dates are equal.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        try {
            System.out.print("Enter first date (dd-MM-yyyy): ");
            LocalDate date1 = LocalDate.parse(scanner.nextLine(), formatter);

            System.out.print("Enter second date (dd-MM-yyyy): ");
            LocalDate date2 = LocalDate.parse(scanner.nextLine(), formatter);

            compareDates(date1, date2);

        } catch (Exception exception) {
            System.out.println("Invalid date. Please enter valid dates.");
        }

        scanner.close();
    }
}