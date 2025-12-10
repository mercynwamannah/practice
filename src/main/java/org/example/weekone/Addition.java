package org.example.weekone;

import java.util.Scanner;

public class Addition {

    static void main(){

        Scanner sc = new Scanner(System.in);

        System.out.println("Kindly enter first number: ");
        int firstNumber = sc.nextInt();

        System.out.println("Kindly enter second number: ");
        int secondNumber = sc.nextInt();

        int sum = firstNumber + secondNumber;
        System.out.println("The sum of the two numbers is " + sum);
    }
}
