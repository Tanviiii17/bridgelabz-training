package com.capgemini.training.strings.level1;

public class NullPointerExceptionDemo {

    public static void generateException() {
        String text = null;
        int length = text.length();

        System.out.println("String length: " + length);
    }

    public static void handleException() {
        String text = null;

        try {
            int length = text.length();
            System.out.println("String length: " + length);
        } catch (NullPointerException exception) {
            System.out.println("NullPointerException handled: "
                    + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
            generateException();
        } catch (NullPointerException exception) {
            System.out.println("Exception generated: NullPointerException");
        }

        System.out.println("\nHandling the exception:");

        handleException();
    }
}