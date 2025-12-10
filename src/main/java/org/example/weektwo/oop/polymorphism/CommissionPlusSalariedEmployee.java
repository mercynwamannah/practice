package org.example.weektwo.oop.polymorphism;

public class CommissionPlusSalariedEmployee extends CommissionEmployee {

    private double salary;

    public CommissionPlusSalariedEmployee(String firstName, String lastName, String idNo,
                                          double salary, double grossSales, double commissionRate){
        super(firstName, lastName, idNo, grossSales, commissionRate);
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
        return "CommissionPlusSalariedEmployee{" + super.toString() +
                " salary=" + getSalary() +
                '}';
    }

    public double earnings() {
        return super.earnings() + getSalary() + (0.1 * getSalary());
    }
}
