package org.example.weektwo.oop.assignment;

public class Cylinder extends Shape {

    /** Formula
     * r = radius, h = height
     * Total Surface Area: A = 2πr² + 2πrh
     * Perimeter (not meaningful for 3D shape)
     * Volume: V = πr²h
     */

    private final double PI = Math.PI;

    public Cylinder(double radius, double height) {
        super(0,0, height, radius);
    }

    public double area() {
        return (2 * PI * Math.pow(getRadius(), 2) + (2 * PI * getRadius() * getHeight()));
    }

    public double perimeter() {
        return 0;
    }

    public double volume() {
        return PI * Math.pow(getRadius(), 2) * getHeight();
    }

}
