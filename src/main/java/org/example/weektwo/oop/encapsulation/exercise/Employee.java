package org.example.weektwo.oop.encapsulation.exercise;

import java.util.Scanner;

public class Employee {

    /**
     * 3. Employee Salary Manager (Intermediate)
     * Create an Employee class with:
     * Private fields: name, salary, position
     * Getters for all fields
     * Setter for salary that prevents salary from dropping below 30,000
     * Method increaseSalary(double percent)
     * Method displayInfo()
     * */

    private String name;
    private String position;
    private double salary;

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setPosition(String position){
        this.position = position;
    }

    public String getPosition(){
        return this.position;
    }

    public void setSalary(double salary){

        if (salary < 30_000) throw new IllegalArgumentException("Salary can't be less than minimum wage");
        this.salary = salary;
    }

    public double getSalary(){
        return this.salary;
    }

    public void increaseSalary(double percent){
        salary = salary + (salary * percent / 100);
    }

    public void displayInfo(){
        System.out.printf("Employee Details:\nName - %s\nPosition - %s\nSalary - %.2f\n",
                getName(), getPosition(), getSalary());
    }

    static void main() {

        Employee employee = new Employee();
        Scanner sc = new Scanner(System.in);

        System.out.println("Kindly enter employee name: ");
        String employeeName = sc.nextLine();
        employee.setName(employeeName);

        System.out.println("Kindly enter employee position: ");
        String employeePosition = sc.nextLine();
        employee.setPosition(employeePosition);

        System.out.println("Kindly enter employee salary: ");
        double employeeSalary = sc.nextDouble();
        employee.setSalary(employeeSalary);

        employee.displayInfo();

        System.out.println("Kindly enter percentage for salary increase: ");
        double percentage = sc.nextDouble();
        employee.increaseSalary(percentage);

        System.out.printf("After salary increase, salary is: %.2f\n", employee.getSalary());
    }
}
