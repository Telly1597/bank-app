package com.bank.model;

public abstract class Account {

    protected double balance;
    protected Customer customer;

    public Account(double balance, Customer customer) {
        this.balance = balance;
        this.customer = customer;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public abstract void withdraw(double amount);
}