package com.bank.model;

public class SavingsAccount extends Account {

    public SavingsAccount(double balance, Customer customer) {
        super(balance, customer);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds in savings account for " + customer.getFullName());
        }
    }
}