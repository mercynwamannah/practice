package org.example.weekone;

import java.util.Scanner;

public class FirstAssignment {

    /*
     Assignment - 1/12/25

     1. (Diameter, Circumference and Area of a Circle) Write an application that inputs from the
     user the radius of a circle as an integer and prints the circle’s diameter, circumference
     and area.

     2. (Arithmetic, Smallest and Largest) Write an application that inputs three integers from
     the user and displays the sum, average, product, smallest and largest of the numbers.
     Use the techniques

     */

    static void circleOperations(){

        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter the radius of a circle (as an integer): ");
        int radius = sc.nextInt();

        //diameter = 2r
        int diameter = 2 * radius;
        System.out.println("Diameter: " + diameter);

        //circumference = 2πr
        double pi = Math.PI;
        double circumference = 2 * pi * radius;
        System.out.println("Circumference: " + circumference);

        //area = πr2
        double area = pi * radius * radius;
        System.out.println("Area: " + area);
    }

     static void arithmetic(){

        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter first number: ");
        int firstNumber = sc.nextInt();

        System.out.println("Kindly enter second number: ");
        int secondNumber = sc.nextInt();

        System.out.println("Kindly enter third number: ");
        int thirdNumber = sc.nextInt();

        //sum
        int sum = firstNumber + secondNumber + thirdNumber;
        System.out.println("Sum: " + sum);

        //average
        int average = sum / 3;
        System.out.println("Average: " + average);

        //product
        int product = firstNumber * secondNumber * thirdNumber;
        System.out.println("Product: " + product);

        //smallest
        int smallest = Math.min(firstNumber, Math.min(secondNumber, thirdNumber));
        System.out.println("Smallest number: " + smallest);

        /*
        if (firstNumber < secondNumber && firstNumber < thirdNumber) {

            smallest = firstNumber;
        } else if (secondNumber < firstNumber && secondNumber < thirdNumber) {
            smallest = secondNumber;
        }else{
            smallest = thirdNumber;
        }
        System.out.println("Smallest number: " + smallest);
        */

        //largest
        int largest = Math.max(firstNumber, Math.max(secondNumber,thirdNumber));
        System.out.println("Largest number: " + largest);
    }


    static void main(){

        System.out.println("----------Circle Operations------------");
        circleOperations();

        System.out.println("----------------------------------------");

        System.out.println("------Arithmetic for three numbers------");
        arithmetic();


        /* //Selection statement
        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly choose a number - 1 for Circle operations, 2 for Arithmetic calculations");
        int number = sc.nextInt(); //menu instead of number

        if (number == 1){
            circleOperations();
        }
        else if (number == 2 ){
            arithmetic();
        }
        else{
            System.out.println("Cancelled");
        }
        */

        //Non - static method
        //FirstAssignment fa = new FirstAssignment();
        //fa.arithmetic();

    }
}

