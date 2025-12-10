package org.example.weektwo.oop.inheritance;

public class SalariedEmployee extends Employee{

    private double salary;

    public SalariedEmployee(String firstName, String lastName, String idNo, double salary){
        super(firstName, lastName, idNo);
        this.salary = salary;
    }

    public void setSalary(double salary){
        this.salary = salary;
    }

    public double getSalary(){
        return salary;
    }

    @Override
    public String toString() {
        return "SalariedEmployee{" + super.toString() +
                "salary=" + getSalary() +
                '}';
    }
}

