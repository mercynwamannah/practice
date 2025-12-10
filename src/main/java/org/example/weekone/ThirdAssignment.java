package org.example.weekone;

import java.util.Random;

public class ThirdAssignment {

    /*
     Assignment - 4/12/25

     1. Create a method that generates an OTP

     */

    public static int OTP_LENGTH = 4;

    public static String generateOTP(){

        Random random = new Random();
        String otp = "";

        for (int i = 1; i<=OTP_LENGTH; i++){

            int number = random.nextInt(10);
            otp += number;
        }
        return otp;
    }

    static void main(){
        String result = generateOTP();
        System.out.println("Your OTP is: " + result);
    }

}
