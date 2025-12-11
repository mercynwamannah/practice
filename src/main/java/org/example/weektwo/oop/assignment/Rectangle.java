package org.example.weektwo.oop.assignment;

public class Rectangle extends Shape {

    /** Formula
     * l = length, w = width
     * Area: A = l × w
     * Perimeter: P = 2(l + w)
     * Volume (rectangular prism): V = l × w × height
     */

    public Rectangle(double length, double width) {
        super(length, width, 0, 0);
    }

    public double area() {
        return getLength() * getWidth();
    }

    public double perimeter() {
        return 2 * (getLength() + getWidth());
    }

    public double volume() {
        return 0;
    }

}
