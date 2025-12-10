package org.example.weekone;

import java.util.Scanner;

public class Operators {

    static void multiples(){

        //Arithmetic Operators - plus, minus, division, modulo, increment, decrement

        //%d - integer, %.f - float, %s - String


        /*
        Exercise 5 - Data Types, Basic Operators, Input and Output statements, Variables and Expressions

        Write an application that reads two integers, determines whether the first is a
        multiple of the second and prints the result. [Hint: Use the remainder operator.

        */

        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter the first number: ");
        int firstNumber = sc.nextInt();

        System.out.println("Kindly enter second number: ");
        int secondNumber = sc.nextInt();

        int modulo = firstNumber % secondNumber;

        if (modulo == 0) {
            System.out.printf("The first number %d is a multiple of %d%n", firstNumber, secondNumber);
        } else {
            System.out.printf("The first number %d is not a multiple of %d%n", firstNumber, secondNumber);
        }
    }

    //Relational - ==, !=, <, <=, >, >=

    // Assignment - =, +=, -=

    // Logical - AND &&, OR || , NOT !!

    static void logicalExample(){

        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter your username: ");
        String username = sc.nextLine();

        System.out.println("Kindly enter your password: ");
        String password = sc.nextLine();

        System.out.println(username.equals("mercy") && password.equals("mercy@disep"));

    }

    static void classAverage(){

         /*
        Exercise 1  - Control Structures

        A class of ten students took a quiz. The grades (integers in the range 0–100) for this quiz are available to you.
        Determine the class average on the quiz.
        */

        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter first grade: ");
        int first = sc.nextInt();

        System.out.println("Kindly enter second grade: ");
        int second = sc.nextInt();

        System.out.println("Kindly enter third grade: ");
        int third = sc.nextInt();

        System.out.println("Kindly enter fourth grade: ");
        int fourth = sc.nextInt();

        System.out.println("Kindly enter fifth grade: ");
        int fifth = sc.nextInt();

        System.out.println("Kindly enter sixth grade: ");
        int sixth = sc.nextInt();

        System.out.println("Kindly enter seventh grade: ");
        int seventh = sc.nextInt();

        System.out.println("Kindly enter eighth grade: ");
        int eighth = sc.nextInt();

        System.out.println("Kindly enter the nineth grade: ");
        int ninth = sc.nextInt();

        System.out.println("Kindly enter tenth grade: ");
        int tenth = sc.nextInt();

        int sum = first + second + third + fourth + fifth + sixth + seventh + eighth + ninth + tenth;

        int average = sum / 10;
        System.out.println("The class average is: " + average);
    }

    static void execise(){

         /*
        Exercise 2  - Control Structures

        You have a number, if the number is divisible by 3, print fizz
        if it is divisible by 5, print Buzz
        If it is both divisible by 3 and 5, print Fizz Buzz
        .
        */

        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter a number: ");
        int number = sc.nextInt();

        if (number % 3 == 0) {
            System.out.print("Fizz");
        } else if(number % 5 == 0) {
            System.out.println("Buzz");
        } else if(number % 3 == 0 && number % 5 == 0){
            System.out.println("Fizz Buzz");
        }else{
            System.out.println("The number is not divisible by 3,5 or both!");
        }

//        if (number % 3 == 0 && number % 5 == 0) {
//            System.out.println("Fizz Buzz");
//        } else if (number % 3 == 0) {
//            System.out.println("Fizz");
//        } else if (number % 5 == 0) {
//            System.out.println("Buzz");
//        } else {
//            System.out.println("The number is not divisible by 3, 5, or both!");
//        }
    }


    static void main(){

//        multiples();
//        logicalExample();
//        classAverage();
        execise();
    }
}
