package org.example.weektwo.oop.inheritance;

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

    public double commissionPlusSalaryEarnings(){
        return getSalary() + super.earnings();
    }

    /**
     * @Override
     *     public String toString() {
     *         return "CommissionPlusSalariedEmployee{ " +
     *                 "firstName='" + super.getFirstName() + '\'' +
     *                 ", lastName='" + super.getLastName() + '\'' +
     *                 ", idNo='" + super.getIdNo() + '\'' +
     *                 ", grossSales='" + super.getGrossSales() + '\'' +
     *                 ", commissionRate=" + super.getCommissionRate() + '\'' +
     *                 ", salary='" + getSalary() +
     *                 '}';
     *     }*/

    @Override
    public String toString() {
        return "CommissionPlusSalariedEmployee{" + super.toString() +
                " salary=" + getSalary() +
                '}';
    }

}
