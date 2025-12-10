package org.example.weektwo.oop.encapsulation;

public class Account {

    private String customerName;
    private AccountType accountType;
    private double accountBalance;

    //constructors
    public Account(){
        // default constructor - no argument constructor
    }

    public Account(String customerName){
        this.customerName = customerName;
    }

    public Account(String customerName, AccountType accountType){
        this.customerName = customerName;
        this.accountType = accountType;
    }

    public Account(String customerName, AccountType accountType, double accountBalance){
        this.customerName = customerName;
        this.accountType = accountType;
        this.accountBalance = accountBalance;
    }

    // setter and getters

    public void setCustomerName(String customerName){
        this.customerName = customerName;
    }

    public String getCustomerName(){
        return this.customerName;
    }

    public void setAccountType(AccountType accountType){
        this.accountType = accountType;
    }

    public AccountType getAccountType(){
        return this.accountType;
    }

    public void setAccountBalance(double accountBalance){
        this.accountBalance = accountBalance;
    }

    public void depositFunds(double amount){
        this.accountBalance = accountBalance + amount;
    }

    public void withdrawFunds(double amount){

        if (amount > accountBalance){
            throw new IllegalArgumentException("Insufficient Funds");
        }
        this.accountBalance = accountBalance - amount;
    }

    public double getAccountBalance(){
        return this.accountBalance;
    }

    public void displayMessage(){
        System.out.printf("Customer Name: %s\nAccount Type: %s\nAccount Balance: %s\n",
                customerName, accountType, accountBalance);
    }
}
