package org.example.weektwo.oop.inheritance;

public class CommissionEmployee extends Employee{

    private double grossSales;
    private double commissionRate;

    public CommissionEmployee(String firstName, String lastName, String idNo, double grossSales, double commissionRate) {
        super(firstName, lastName, idNo);
        this.grossSales = grossSales;
        this.commissionRate = commissionRate;
    }

    public double getGrossSales() {
        return grossSales;
    }

    public void setGrossSales(double grossSales) {
        this.grossSales = grossSales;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
        this.commissionRate = commissionRate;
    }

    //earnings
    public double earnings(){
        return getCommissionRate() * getGrossSales();
    }

    /**
     * @Override
     *     public String toString() {
     *         return "CommissionEmployee{" +
     *                 "firstName='" + super.getFirstName() + '\'' +
     *                 ", lastName='" + super.getLastName() + '\'' +
     *                 ", idNo='" + super.getIdNo() + '\'' +
     *                 ", grossSales='" + getGrossSales() + '\'' +
     *                 ", commissionRate='" + getCommissionRate() +
     *                 '}';
     *     }*/

    @Override
    public String toString() {
        return "CommissionEmployee{" + super.toString() +
                "grossSales=" + grossSales +
                ", commissionRate=" + commissionRate +
                '}';
    }
}
