package org.example.weektwo.oop.encapsulation;

import java.util.Scanner;

public class AccountTest {

    static void main() {

        Account account = new Account(); // def constructor
        Account account1 = new Account("Mercy"); // one parameter constructor
        Account account2 = new Account("Mercy", AccountType.SAVINGS); // one parameter constructor
        Account account3 = new Account("Mercy", AccountType.CURRENT, 1_000_000); // one parameter constructor

        Scanner sc = new Scanner(System.in);

//        System.out.println("Kindly enter customer's name: ");
//        String customerName = sc.nextLine();
//        account1.setCustomerName(customerName);

        System.out.println("Kindly enter account type: ");
        AccountType accountType = AccountType.valueOf(sc.nextLine());
        account1.setAccountType(accountType);

        account1.displayMessage();

        System.out.println("Kindly enter amount to deposit: ");
        double amountToDeposit = sc.nextDouble();
        account1.depositFunds(amountToDeposit);

        System.out.printf("Account Balance is: %.2f\n", account1.getAccountBalance());

        System.out.println("Kindly enter amount to withdraw: ");
        double amountToWithdraw = sc.nextDouble();
        account1.withdrawFunds(amountToWithdraw);

        System.out.printf("After debit, account Balance is: %.2f\n", account1.getAccountBalance());

    }
}
