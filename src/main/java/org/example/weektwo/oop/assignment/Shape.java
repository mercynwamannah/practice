package org.example.weektwo.oop.assignment;

public abstract class Shape {

    /*** Question
     * Create an abstract class called Shape.
     * It should consist of length and width as instance variables.
     * Let Shape contain abstract methods to calculate area, perimeter and volume.
     * Create child classes, Square, Rectangle, Circle, Trapezium, Cylinder and Cube that inherits from shape and
     * provides implementation for the area, perimeter and volume methods in Shape
     */

    private double length;
    private double width;
    private double height;
    private double radius;

    public Shape(double length, double width, double height, double radius) {
        this.length = length;
        this.width = width;
        this.height = height;
        this.radius = radius;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getLength() {
        return length;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getWidth() {
        return width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public String toString() {

        String result = "Area: " + area() + "\n";

        if (volume() > 0) {
            result += "Volume: " + volume() + "\n";
        }
        if (perimeter() > 0) {
            result += "Perimeter: " + perimeter() + "\n";
        }

        return result;
    }

    public abstract double area();
    public abstract double perimeter();
    public abstract double volume();
}
