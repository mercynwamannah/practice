package org.example.weektwo.oop.inheritance;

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

    public double earnings(){
        return getBasePay() * getNumberOfHours();
    }

    @Override
    public String toString() {
        return "HourlyEmployee{" +
                "firstName='" + super.getFirstName() + '\'' +
                ", lastName='" + super.getLastName() + '\'' +
                ", idNo='" + super.getIdNo() + '\'' +
                ", numberOfHours=" + numberOfHours +
                ", basePay=" + basePay +
                '}';
    }
}
