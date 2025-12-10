package org.example.weektwo.oop.encapsulation.exercise;

import java.util.Scanner;

public class Student {

    /*
     * 1. Student Grade System (Beginner)
     * Create a Student class with:
     * Private fields: name, age, grade
     * Getters for all fields
     * Setter for grade that only accepts values between 0 and 100
     * A method isPassed() that returns true if grade ≥ 50
     * Write a main method to test it.
     */

    private String name;
    private int age;
    private int grade;

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setAge(int age){
        this.age = age;
    }

    public int getAge(){
        return this.age;
    }

    public void setGrade(int grade){

        if (grade < 0 || grade > 100){
            throw new IllegalArgumentException("Invalid value");
        }
        this.grade = grade;
    }

    public boolean isPassed(){

        return getGrade() >= 50;
    }

    public int getGrade(){
        return this.grade;
    }

    public void displayMessage(){
        System.out.printf("Student Details: \nName - %s\nAge - %d\nGrade - %d\nPassed - %s",
                getName(), getAge(), getGrade(), isPassed());
    }


    static void main() {

        Student student = new Student();
        Scanner sc = new Scanner(System.in);

        System.out.println("Kindly enter student's name: ");
        String studentName = sc.nextLine();
        student.setName(studentName);

        System.out.println("Kindly enter student's age: ");
        int studentAge = sc.nextInt();
        student.setAge(studentAge);

        System.out.println("Kindly enter student's grade: ");
        int studentGrade = sc.nextInt();
        student.setGrade(studentGrade);

        student.displayMessage();

    }
}
