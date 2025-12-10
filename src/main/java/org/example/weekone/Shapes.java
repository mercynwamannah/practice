package org.example.weekone;

import java.util.Scanner;

public class Shapes {

    public static void areaOfCircle(int radius){
        double area = Math.PI * Math.pow(radius, 2);
        System.out.printf("Area of a circle is: %.2f\n", area);
    }

    public static void perimeterOfCircle(int radius){
        double perimeter = 2 * Math.PI * radius;
        System.out.printf("Perimeter of a circle is: %.2f\n", perimeter);
    }

    public static void diameterOfCircle(int radius){
        double diameter = (double) radius * 2;
        System.out.printf("Diameter of a circle is: %.2f\n", diameter);
    }

    public static void areaOfRectangle(int length, int width){
        int area = length * width;
        System.out.printf("Area of a rectangle is: %d\n", area);
    }

    public static void perimeterOfRectangle(int length, int width){
        int perimeter = 2 * (length + width);
        System.out.printf("Perimeter of a rectangle is: %d\n", perimeter);
    }


    static void main(){

        Scanner sc = new Scanner(System.in);
        System.out.println("Please select a number, 1 for circle operations and 2 for rectangle operations");
        int menu = sc.nextInt();

        if (menu == 1){

            System.out.println("Kindly enter radius of a circle:");
            int radius = sc.nextInt();

            areaOfCircle(radius);
            perimeterOfCircle(radius);
            diameterOfCircle(radius);

        }

        if ( menu == 2) {

            System.out.println("Kindly enter length of a rectangle:");
            int length = sc.nextInt();

            System.out.println("Kindly enter width of a rectangle:");
            int width = sc.nextInt();

            areaOfRectangle(length, width);
            perimeterOfRectangle(length, width);
        }

        //sumOfAreaOfCircleAndRectangle(); // not void method

    }

    public static double areaOfCircle2(int radius){
        double area = Math.PI * Math.pow(radius, 2);
        return area;
    }

    public static int areaOfRectangle2(int length, int width){
        int area = length * width;
        return area;
    }

    public static void sumOfAreaOfCircleAndRectangle(){
        double sum = areaOfCircle2(4) + areaOfRectangle2(4,5);
        System.out.println("The sum of the area of circle and rectangle is: " + sum);
    }
}
