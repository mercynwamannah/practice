package org.example.weektwo.oop.encapsulation.exercise;

import java.util.Scanner;

public class Product {

    /**
     * Online Shopping Cart Item (Advanced) - my work
     * Create a Product class with:
     * Private fields: name, price, quantity
     * Getters for all fields
     * Setters that:
     * Prevent negative price
     * Prevent negative quantity
     * Add methods:
     * increaseQuantity(int amount)
     * decreaseQuantity(int amount) but prevent quantity from going below zero
     */

    private String name;
    private int price;
    private int quantity;

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setPrice(int price){
        if (price < 0) throw new IllegalArgumentException("Price can not be negative");
        this.price = price;
    }

    public int getPrice(){
        return this.price;
    }

    public void setQuantity(int quantity){
        if(quantity < 0) throw new IllegalArgumentException("Quantity can not be negative");
        this.quantity = quantity;
    }

    public int getQuantity(){
        return this.quantity;
    }

    public void increaseQuantity(int amount){
        quantity = getQuantity() + amount;
    }

    public void decreaseQuantity(int amount){
        quantity = getQuantity() - amount;
        if (quantity < 0) throw new IllegalArgumentException("Quantity can not be less than 0");
    }

    public void displayInfo(){
        System.out.printf("Product Information: \nName - %s\nPrice - %d\nQuantity - %d\n",
                getName(), getPrice(), getQuantity());
    }

    static void main() {
        Product product = new Product();
        Scanner sc = new Scanner(System.in);
        System.out.println("Kindly enter product's name");
        String name = sc.nextLine();
        product.setName(name);

        System.out.println("Kindly enter product's price");
        int price = sc.nextInt();
        product.setPrice(price);

        System.out.println("Kindly enter product's quantity");
        int quantity = sc.nextInt();
        product.setQuantity(quantity);

        product.displayInfo();

        System.out.println("Kindly enter amount to increase quantity: ");
        int quantityToIncrease = sc.nextInt();
        product.increaseQuantity(quantityToIncrease);
        System.out.printf("After increase, the quantity is - %d\n", product.getQuantity());

        System.out.println("Kindly enter amount to decrease quantity");
        int quantityToDecrease = sc.nextInt();
        product.decreaseQuantity(quantityToDecrease);
        System.out.printf("After decrease, the quantity is - %d\n", product.getQuantity());

    }
}
