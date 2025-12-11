package org.example.weektwo.oop.assignment;

public class Trapezium extends Shape{

    /** Formula
     * Let a = top base, b = bottom base, h = height, s₁ & s₂ = slanted sides (for perimeter)
     * Area: A = ½ × (a + b) × h
     * Perimeter: P = a + b + s₁ + s₂
     * Volume (trapezoidal prism): V = Area × height_of_prism
     */

    private double topBase;
    private double bottomBase;
    private double firstSlantedSide;
    private double secondSlantedSide;

    public Trapezium(double height, double topBase, double bottomBase,
                     double firstSlantedSide, double secondSlantedSide) {
        super(0, 0, height, 0);
        this.topBase = topBase;
        this.bottomBase = bottomBase;
        this.firstSlantedSide = firstSlantedSide;
        this.secondSlantedSide = secondSlantedSide;
    }

    public void setTopBase(double topBase) {
        this.topBase = topBase;
    }

    public double getTopBase() {
        return topBase;
    }

    public void setBottomBase(double bottomBase) {
        this.bottomBase = bottomBase;
    }

    public double getBottomBase() {
        return bottomBase;
    }

    public void setFirstSlantedSide(double firstSlantedSide) {
        this.firstSlantedSide = firstSlantedSide;
    }

    public double getFirstSlantedSide() {
        return firstSlantedSide;
    }

    public void setSecondSlantedSide(double secondSlantedSide) {
        this.secondSlantedSide = secondSlantedSide;
    }

    public double getSecondSlantedSide() {
        return secondSlantedSide;
    }

    public double area() {
        return 0.5 * (topBase + bottomBase) * getHeight();
    }

    public double perimeter() {
        return topBase + bottomBase + firstSlantedSide + secondSlantedSide;
    }

    public double volume() {
        return 0;
    }

}
