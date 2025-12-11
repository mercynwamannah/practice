package org.example.weektwo.oop.assignment;

public class Circle extends Shape {

    /** Formula
     * Area: A = πr²
     * Perimeter / Circumference: C = 2πr
     */

    private final double PI = Math.PI;

    public Circle(double radius) {
        super(0, 0, 0, radius);
    }

    public double area() {
        return PI * Math.pow(getRadius(), 2);
    }

    public double perimeter() {
        return 2  * PI * getRadius();
    }

    public double volume() {
        return 0;
    }

}
