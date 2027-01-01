package com.capgemini.training.builtinfunctions.logicbuilding;

import java.util.Scanner;

public class TemperatureConverter {

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Temperature Converter");
        System.out.println("1. Fahrenheit to Celsius");
        System.out.println("2. Celsius to Fahrenheit");

        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.print("Enter temperature in Fahrenheit: ");
            double fahrenheit = scanner.nextDouble();

            double celsius = fahrenheitToCelsius(fahrenheit);

            System.out.printf("Temperature in Celsius: %.2f%n", celsius);

        } else if (choice == 2) {
            System.out.print("Enter temperature in Celsius: ");
            double celsius = scanner.nextDouble();

            double fahrenheit = celsiusToFahrenheit(celsius);

            System.out.printf("Temperature in Fahrenheit: %.2f%n", fahrenheit);

        } else {
            System.out.println("Invalid choice.");
        }

        scanner.close();
    }
}