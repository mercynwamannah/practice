package org.example.weektwo.oop.inheritance;

public class EmployeeTest {

    static void main() {

        System.out.println();
        System.out.println("Commission Employee");
        CommissionEmployee commissionEmployee = new CommissionEmployee(
                "Mercy", "Nwamannah", "001", 50000, 5);

        System.out.printf(commissionEmployee + "\nEarnings: %.2f\n", commissionEmployee.earnings());
        System.out.println(commissionEmployee instanceof Employee);

        System.out.println();
        System.out.println("Hourly Employee");
        HourlyEmployee hourlyEmployee = new HourlyEmployee(
                "Mercy", "Nwamannah", "001", 6, 10000);

        System.out.printf(hourlyEmployee + "\nEarnings: %.2f\n", hourlyEmployee.earnings());
        System.out.println(hourlyEmployee instanceof Employee);

        System.out.println();
        System.out.println("Salaried Employee");
        SalariedEmployee salariedEmployee = new SalariedEmployee(
                "Mercy", "Nwamannah", "001", 500000);
        System.out.println(salariedEmployee);

        System.out.println();
        System.out.println("Commission Plus Salaried Employee");
        CommissionPlusSalariedEmployee commissionPlusSalariedEmployee = new CommissionPlusSalariedEmployee(
                "Mercy", "Nwamannah", "001", 500000, 450000, 25);
        System.out.printf(commissionPlusSalariedEmployee + "\nEarnings: %.2f\n", commissionPlusSalariedEmployee.commissionPlusSalaryEarnings());
    }
}
