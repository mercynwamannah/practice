package org.example.weektwo.oop.encapsulation.exercise;

import java.util.Scanner;

public class Car {

    /**
     * 2. Car Speed Controller (Intermediate)
     * Create a Car class with:
     * Private fields: brand, speed
     * Getter for brand
     * Getter and setter for speed, but:
     * Speed cannot be negative
     * Speed cannot exceed 200
     * Add methods:
     * accelerate(int amount)
     * brake(int amount)
     * Test it in a main method.
     */

    private String brand;
    private int speed;

    public void setBrand(String brand){
        this.brand = brand;
    }

    public String getBrand(){
        return this.brand;
    }

    public void setSpeed(int speed){

        if (speed < 0){
            throw new IllegalArgumentException("Speed can not be negative");
        }else if(speed > 200){
            throw new IllegalArgumentException("Speed can not exceed 200");
        }
        this.speed = speed;
    }

    public void accelerate(int amount){
        speed = getSpeed() + amount;
    }

    public void brake(int amount){
        speed = getSpeed() - amount;
    }

    public int getSpeed(){
        return this.speed;
    }

    public void displayMessage(){
        System.out.printf("Car Details: \nBrand - %s\nSpeed - %d\n",
                getBrand(), getSpeed());
    }


    static void main() {

        Car car = new Car();
        Scanner sc = new Scanner(System.in);

        System.out.println("Kindly enter car brand: ");
        String carBrand = sc.nextLine();
        car.setBrand(carBrand);

        System.out.println("Kindly enter car speed: ");
        int carSpeed = sc.nextInt();
        car.setSpeed(carSpeed);

//        car.displayMessage();

        System.out.println("Kindly enter amount to accelerate: ");
        int amountToAccelerate = sc.nextInt();
        car.accelerate(amountToAccelerate);

        System.out.printf("Speed after accelerating is: %d\n", car.getSpeed());

        System.out.println("Kindly enter amount to brake: ");
        int amountToBrake = sc.nextInt();
        car.brake(amountToBrake);

        System.out.printf("After stepping on brake, speed is: %d\n", car.getSpeed());

    }
}
