package com.capgemini.training.builtinfunctions.datetime;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class DateArithmetic {

    public static LocalDate calculateDate(LocalDate date) {
        date = date.plusDays(7);
        date = date.plusMonths(1);
        date = date.plusYears(2);
        date = date.minusWeeks(3);

        return date;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        System.out.print("Enter date (dd-MM-yyyy): ");
        String input = scanner.nextLine();

        try {
            LocalDate originalDate = LocalDate.parse(input, formatter);

            LocalDate resultDate = calculateDate(originalDate);

            System.out.println("Original Date: "
                    + originalDate.format(formatter));

            System.out.println("Date after arithmetic operations: "
                    + resultDate.format(formatter));

        } catch (Exception exception) {
            System.out.println("Invalid date. Please enter a valid date.");
        }

        scanner.close();
    }
}