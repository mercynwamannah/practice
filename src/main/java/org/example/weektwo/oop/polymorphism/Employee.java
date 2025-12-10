package org.example.weektwo.oop.polymorphism;

public abstract class Employee {

    private String firstName;
    private String lastName;
    private String idNo;

    public Employee(String firstName, String lastName, String idNo) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.idNo = idNo;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getIdNo() {
        return idNo;
    }

    public void setIdNo(String idNo) {
        this.idNo = idNo;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", idNo='" + idNo + '\'' +
                '}';
    }

    public abstract double earnings();
}
