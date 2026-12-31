package com.capgemini.training.methods.level2;

public class RandomNumberAnalysis {

    public static int[] generate4DigitRandomArray(int size) {
        int[] numbers = new int[size];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * 9000) + 1000;
        }

        return numbers;
    }

    public static double[] findAverageMinMax(int[] numbers) {
        double sum = 0;
        int minimum = numbers[0];
        int maximum = numbers[0];

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];

            minimum = (int) Math.min(minimum, numbers[i]);
            maximum = (int) Math.max(maximum, numbers[i]);
        }

        double average = sum / numbers.length;

        double[] results = {average, minimum, maximum};

        return results;
    }

    public static void main(String[] args) {
        int size = 5;

        int[] numbers = generate4DigitRandomArray(size);

        System.out.println("Generated 4-digit random numbers:");

        for (int number : numbers) {
            System.out.println(number);
        }

        double[] results = findAverageMinMax(numbers);

        System.out.println("\nAverage: " + results[0]);
        System.out.println("Minimum: " + results[1]);
        System.out.println("Maximum: " + results[2]);
    }
}