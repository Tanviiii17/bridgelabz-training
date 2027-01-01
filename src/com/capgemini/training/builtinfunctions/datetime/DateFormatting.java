package com.capgemini.training.builtinfunctions.datetime;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateFormatting {

    public static void displayDateFormats(LocalDate date) {
        DateTimeFormatter format1 =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        DateTimeFormatter format2 =
                DateTimeFormatter.ofPattern("yyyy-MM-dd");

        DateTimeFormatter format3 =
                DateTimeFormatter.ofPattern("EEE, MMM dd, yyyy");

        System.out.println("Format 1 (dd/MM/yyyy): "
                + date.format(format1));

        System.out.println("Format 2 (yyyy-MM-dd): "
                + date.format(format2));

        System.out.println("Format 3 (EEE, MMM dd, yyyy): "
                + date.format(format3));
    }

    public static void main(String[] args) {
        LocalDate currentDate = LocalDate.now();

        System.out.println("Current Date: " + currentDate);

        displayDateFormats(currentDate);
    }
}