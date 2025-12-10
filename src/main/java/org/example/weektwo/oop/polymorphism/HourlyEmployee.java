package org.example.weektwo.oop.polymorphism;

public class HourlyEmployee extends Employee {

    private int numberOfHours;
    private double basePay;

    public HourlyEmployee(String firstName, String lastName, String idNo, int numberOfHours, double basePay) {
        super(firstName, lastName, idNo);
        this.numberOfHours = numberOfHours;
        this.basePay = basePay;
    }

    public int getNumberOfHours() {
        return numberOfHours;
    }

    public void setNumberOfHours(int numberOfHours) {
        this.numberOfHours = numberOfHours;
    }

    public double getBasePay() {
        return basePay;
    }

    public void setBasePay(double basePay) {
        this.basePay = basePay;
    }

    @Override
    public String toString() {
        return "HourlyEmployee{" + super.toString() +
                "numberOfHours=" + getNumberOfHours() +
                "basePay=" + getBasePay() +
                '}';
    }

    public double earnings(){

        double hourlyRate = getBasePay() / getNumberOfHours();
        if (getNumberOfHours() > 40){
            return (40 * hourlyRate) + (getNumberOfHours() - 40) * (1.5 * hourlyRate);
        }
        return hourlyRate * getNumberOfHours();
    }
}
