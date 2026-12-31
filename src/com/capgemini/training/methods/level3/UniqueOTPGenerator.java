package com.capgemini.training.methods.level3;

public class UniqueOTPGenerator {

    public static int generateOTP() {
        int otp = (int) (Math.random() * 900000) + 100000;
        return otp;
    }

    public static boolean areUnique(int[] otps, int currentIndex, int otp) {
        for (int i = 0; i < currentIndex; i++) {
            if (otps[i] == otp) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[] otps = new int[10];

        for (int i = 0; i < otps.length; i++) {
            int otp;

            do {
                otp = generateOTP();
            } while (!areUnique(otps, i, otp));

            otps[i] = otp;
        }

        System.out.println("Ten Unique Six-Digit OTPs:");

        for (int i = 0; i < otps.length; i++) {
            System.out.println("OTP " + (i + 1) + ": " + otps[i]);
        }

        System.out.println("\nAll OTPs are unique.");
    }
}
