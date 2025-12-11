package org.example.weektwo.oop.assignment;

public class Square extends Shape {

    /** Formula
     * s = side length
     * Area: A = s²
     * Perimeter: P = 4s
     * Volume (if it’s a square prism): V = s² × height
     */

    public Square(double length) {
        super(length, 0, 0, 0);
    }

    public double area() {
        return Math.pow(getLength(), 2);
    }

    public double perimeter() {
        return 4 * getLength();
    }

    public double volume() {
        return 0;
    }

}
