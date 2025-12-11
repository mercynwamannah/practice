package org.example.weektwo.oop.assignment;

import java.util.Scanner;

public class ShapeTest {

    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Square");
        System.out.print("Kindly enter side length of square: ");
        double squareSide = sc.nextDouble();
        Square square = new Square(squareSide);
        System.out.println(square);

        System.out.println("Rectangle");
        System.out.print("Kindly enter length of rectangle: ");
        double rectangleLength = sc.nextDouble();
        System.out.print("Kindly enter width of rectangle: ");
        double rectangleWidth = sc.nextDouble();
        Rectangle rectangle = new Rectangle(rectangleLength, rectangleWidth);
        System.out.println(rectangle);

        System.out.println("Circle");
        System.out.print("Kindly enter radius of circle: ");
        double circleRadius = sc.nextDouble();
        Circle circle = new Circle(circleRadius);
        System.out.println(circle);

        System.out.println("Trapezium");
        System.out.print("Kindly enter height of trapezium: ");
        double trapeziumHeight = sc.nextDouble();
        System.out.print("Kindly enter top base of trapezium: ");
        double trapeziumTopBase = sc.nextDouble();
        System.out.print("Kindly enter bottom base of trapezium: ");
        double trapeziumBottomBase = sc.nextDouble();
        System.out.print("Kindly enter first slanted side of trapezium: ");
        double trapeziumFirstSlantedSide = sc.nextDouble();
        System.out.print("Kindly enter second slanted side of trapezium: ");
        double trapeziumSecondSlantedSide = sc.nextDouble();
        Trapezium trapezium = new Trapezium(trapeziumHeight, trapeziumTopBase, trapeziumBottomBase,
                trapeziumFirstSlantedSide, trapeziumSecondSlantedSide);
        System.out.println(trapezium);

        System.out.println("Cylinder");
        System.out.print("Kindly enter radius of cylinder: ");
        double cylinderRadius = sc.nextDouble();
        System.out.print("Kindly enter height of cylinder: ");
        double cylinderHeight = sc.nextDouble();
        Cylinder cylinder = new Cylinder(cylinderRadius, cylinderHeight);
        System.out.println(cylinder);

        System.out.println("Cube");
        System.out.print("Kindly enter length of cube: ");
        double cubeLength = sc.nextDouble();
        Cube cube = new Cube(cubeLength);
        System.out.println(cube);
    }
}
