package org.example.weektwo.oop.assignment;

public class Cube extends Shape {

    /** Formula
     * s = side length
     * Surface Area: A = 6s²
     * Perimeter (sum of all edges): P = 12s
     * Volume: V = s³
     * */

    public Cube(double length) {
        super(length, 0, 0, 0);
    }

    public double area() {
        return 6 * Math.pow(getLength(), 2);
    }

    public double perimeter() {
        return 12 * getLength();
    }

    public double volume() {
        return Math.pow(getLength(), 3);
    }

}
