package org.example.weektwo.oop.polymorphism;

public class EmployeeTest {

    static void main() {

        SalariedEmployee salariedEmployee = new SalariedEmployee(
                "Mercy", "Nwamannah", "001", 500000);
        System.out.printf(salariedEmployee + "\nEarnings: %.2f\n", salariedEmployee.earnings());

        HourlyEmployee hourlyEmployee = new HourlyEmployee(
                "Mercy", "Nwamannah", "001", 45, 450000);
        System.out.printf(hourlyEmployee + "\nEarnings: %.2f\n", hourlyEmployee.earnings());

        CommissionEmployee commissionEmployee = new CommissionEmployee(
                "Mercy", "Nwamannah", "001", 50000, 5);
        System.out.printf(commissionEmployee + "\nEarnings: %.2f\n", commissionEmployee.earnings());

        CommissionPlusSalariedEmployee commissionPlusSalariedEmployee = new CommissionPlusSalariedEmployee(
                "Mercy", "Nwamannah", "001", 500000, 5000, 5);
        System.out.printf(commissionPlusSalariedEmployee + "\nEarnings: %.2f\n", commissionPlusSalariedEmployee.earnings());
    }
}
