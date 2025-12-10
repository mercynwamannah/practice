package org.example.weekone;

import java.util.Scanner;

public class Loops {

    //There are three types of loops, for, while and do while loop

    /*
    * 2-12-25 For loop
    * Format - for(beginning point, ending point, change factor)
    * Examples - i. sum of numbers from 1 to 10
    */

    static void forLoopExerciseOne(){


        for (int counter = 1; counter <= 10; counter++){
            System.out.println(counter);
        }
    }

    static void forLoopExerciseTwo(){

        // sum of 1 - 10

        int sum = 0;
        for (int counter = 1; counter <= 10; counter++){
            sum = sum + counter; //sum += counter;
            System.out.println(sum);
        }
    }

    static void forLoopExerciseThree(){

        // sum of even numbers

        int sum = 0;
        for (int counter = 0; counter <= 10; counter+=2){

            sum = sum + counter; //sum += counter;
            //System.out.println(sum);
            // 0+0 = 0, 0+2=2
        }
        //if it is outside the bracket above, displays total sum - if in the loop,
        // it displays the sum after every iteration
        System.out.println("The sum is: " + sum);

    }

    static void forLoopExerciseFour(){

        // print numbers in descending from 20 to 1

        for (int i = 20; i >= 1; i--){
            System.out.println(i);

        }

    }

    static void forLoopExerciseFive(){

        // user should input a number, write a loop based on the user input in descending order - my work

        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter a number");
        int number = sc.nextInt();

        for (int i = number; i>= 1; i--){
            System.out.println(i);
        }

    }

    static void forLoopExerciseSix(){

        //product of numbers from one to ten
        int product = 1; // not 0 because anything times 0 is 0
        for (int counter = 1; counter <= 10; counter++){
            product = product * counter;
        }
        System.out.println(product);

    }

    static void forLoopExerciseSeven(){

        //multiples of 5

        int multiple = 5;
        int result;
        for (int counter = 1; counter <= 12; counter++){
            result = multiple * counter;
            System.out.println(result);

        }
    }

    static void forLoopExerciseEight(){

        //factorial of 5

        int factorial = 1;

        for (int i = 1; i <= 5; i++){
            factorial = factorial * i;

        }
        System.out.println(factorial);

    }

    static void forLoopExerciseNine(){

        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int score;

        for(int i = 1; i <= 10; i++){

            System.out.println("Kindly enter a score: ");
            score = sc.nextInt();

            if (score < 0 || score > 100){
                System.out.println("Invalid score, try again!");
            }else{
                System.out.println("Value of i: " + i);
                sum = sum + score;
            }

        }

        double average = (double) sum/10;
        System.out.printf("The average of the scores: %.2f", average);

    }

    static void forLoopExerciseTen(){ // arbitrary number

        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter the number of students you want to grade: ");
        int numberOfStudents = sc.nextInt();

        int sum = 0;
        int score;

        for(int i = 1; i <= numberOfStudents; i++){

            System.out.println("Kindly enter a score: ");
            score = sc.nextInt();

            if (score < 0 || score > 100){
                System.out.println("Invalid score, try again!");
            }else{
                System.out.println("Value of i: " + i);
                sum = sum + score;
            }

        }

        double average = (double) sum/10;
        System.out.printf("The average of the scores: %.2f", average);

    }

    // While loops


    static void whileLoopExerciseOne(){ // arbitrary number

        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter the number of students you want to grade: ");
        int numberOfStudents = sc.nextInt();

        int i = 1;
        while (i <= numberOfStudents){
            System.out.println("Iterations");
            i++;
        }
    }

    static void whileLoopExerciseTwo(){

        // print numbers from 10 to 1

        int startingPoint = 10;
        while (startingPoint >= 1){
            System.out.println(startingPoint);
            startingPoint--;
        }
    }

    static void whileLoopExerciseThree(){

        int studentScores;
        int gradeCounter = 0;
        int sumOfScores = 0;
        final int sentinelValue = -1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter score or -1 to exit");
        studentScores = sc.nextInt();
        while (studentScores != sentinelValue){
            gradeCounter++;
            sumOfScores = sumOfScores + studentScores;
            System.out.println("Enter score or -1 to exit");
            studentScores = sc.nextInt();
        }
        double average = (double) sumOfScores / gradeCounter;
        System.out.printf("Average of %d scores is %.2f", gradeCounter, average);
    }

    static void forLoopExercise(){ // control structures no 3

        int passCount = 0, failCount = 0;

        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter a result - 1 if the student passed, 2 if the student failed");
        int score = sc.nextInt();

        for (int i = 1; i <= 10; i++){

            if (score <= 0 || score > 2){
                System.out.println("Kindly enter valid score");
            }

            if (score == 1) passCount++;
            if (score == 2) failCount++;

            System.out.println("Kindly enter a result - 1 if the student passed, 2 if the student failed");
            score = sc.nextInt();
        }

        if (passCount > 8) System.out.println("Congrats! Bonus to instructor");

        System.out.printf("%d students passed and %d students failed", passCount, failCount);
    }

    static void doWhileLoopExercise(){

        // sum numbers from 10 to 1
        int i = 1;
        int sum = 0;

        do{
            sum += i;
            i++;
        }

        while (i <= 10);
        System.out.println("Sum is:" + sum);
    }

    static void main(){
        doWhileLoopExercise();
    }

}
