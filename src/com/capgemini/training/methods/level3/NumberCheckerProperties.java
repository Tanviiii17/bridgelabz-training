package com.capgemini.training.methods.level3;

import java.util.Scanner;

public class NumberCheckerProperties {

    public static int countDigits(int number) {
        int count = 0;
        int temp = number;

        if (temp == 0) {
            return 1;
        }

        while (temp > 0) {
            count++;
            temp /= 10;
        }

        return count;
    }

    public static int[] getDigits(int number) {
        int count = countDigits(number);
        int[] digits = new int[count];
        int temp = number;

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = temp % 10;
            temp /= 10;
        }

        return digits;
    }

    public static boolean isDuckNumber(int[] digits) {
        for (int digit : digits) {
            if (digit == 0) {
                return true;
            }
        }

        return false;
    }

    public static boolean isArmstrongNumber(int number, int[] digits) {
        int sum = 0;
        int count = digits.length;

        for (int digit : digits) {
            sum += (int) Math.pow(digit, count);
        }

        return sum == number;
    }

    public static int[] findLargestAndSecondLargest(int[] digits) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int digit : digits) {
            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit > secondLargest && digit < largest) {
                secondLargest = digit;
            }
        }

        return new int[]{largest, secondLargest};
    }

    public static int[] findSmallestAndSecondSmallest(int[] digits) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int digit : digits) {
            if (digit < smallest) {
                secondSmallest = smallest;
                smallest = digit;
            } else if (digit < secondSmallest && digit > smallest) {
                secondSmallest = digit;
            }
        }

        return new int[]{smallest, secondSmallest};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a non-negative number: ");
        int number = scanner.nextInt();

        if (number < 0) {
            System.out.println("Please enter a non-negative number.");
            scanner.close();
            return;
        }

        int count = countDigits(number);
        int[] digits = getDigits(number);

        int[] largestValues = findLargestAndSecondLargest(digits);
        int[] smallestValues = findSmallestAndSecondSmallest(digits);

        System.out.println("Digit Count: " + count);
        System.out.println("Duck Number: " + isDuckNumber(digits));
        System.out.println("Armstrong Number: " + isArmstrongNumber(number, digits));
        System.out.println("Largest Digit: " + largestValues[0]);

        if (largestValues[1] == Integer.MIN_VALUE) {
            System.out.println("Second Largest Distinct Digit: Not Available");
        } else {
            System.out.println("Second Largest Distinct Digit: " + largestValues[1]);
        }

        System.out.println("Smallest Digit: " + smallestValues[0]);

        if (smallestValues[1] == Integer.MAX_VALUE) {
            System.out.println("Second Smallest Distinct Digit: Not Available");
        } else {
            System.out.println("Second Smallest Distinct Digit: " + smallestValues[1]);
        }

        scanner.close();
    }
}