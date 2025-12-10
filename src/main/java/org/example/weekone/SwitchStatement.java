package org.example.weekone;

import java.util.Scanner;

public class SwitchStatement {

    static void switchExampleOne(){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your score (0–100): ");
        int score = sc.nextInt();

        String grade;

        switch (score/ 10){
            case 10,9,8,7:
                grade = "A";
                break;
            case 6:
                grade = "B";
                break;
            case 5:
                grade = "C";
                break;
            case 4:
                grade = "D";
                break;
            default:
                grade = "F";
        }
        System.out.println("Your grade is: " + grade );
    }

    static void switchExampleTwo(){

        // prompt user to enter 1 -7 and display the day in words

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a day of the week (from number 1 - 7) : ");
        int day = sc.nextInt();

        String dayName;

        switch (day){
            case 1:
                dayName = "Sunday";
                break;
            case 2:
                dayName = "Monday";
                break;
            case 3:
                dayName = "Tuesday";
                break;
            case 4:
                dayName = "Wednesday";
                break;
            case 5:
                dayName = "Thursday";
                break;
            case 6:
                dayName = "Friday";
                break;
            case 7:
                dayName = "Saturday";
                break;
            default:
                dayName = "unknown";
        }

        System.out.println("The day is " + dayName);
    }
    
    static void switchExerciseThree(){ // my exercise
        // traffic light, red - stop, yellow - ready, green - go.
        // Prompt user to enter a color and use switch statement to print out corresponding word.
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter a color: ");
        String color = sc.nextLine();
        
        String word = "";
        
        switch (color){
            case "Red": // string
              word = "Stop";
              break;
            case "Yellow":
                word = "Ready";
                break;
            case "Green":
                word = "Go";
                break;
        }
        System.out.println("The word associated with the color is: " + word);
    }

    static void main(){

        switchExerciseThree();
    }

}

