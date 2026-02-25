package com.bank.model;

public class CheckingAccount extends Account {

    private double overdraftLimit = 500; // example: allow negative balance up to -500

    public CheckingAccount(double balance, Customer customer) {
        super(balance, customer);
    }

    @Override
    public void withdraw(double amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds in checking account for " + customer.getFullName());
        }
    }
}