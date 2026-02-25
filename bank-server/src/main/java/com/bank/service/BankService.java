package com.bank.service;

import com.bank.model.Account;
import java.util.ArrayList;
import java.util.List;

public class BankService {

    private List<Account> accounts;

    public BankService() {
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void deposit(Account account, double amount) {
        account.deposit(amount);
        System.out.println("Deposited " + amount + " to " + account.getCustomer().getFullName() + "'s account");
    }

    public void withdraw(Account account, double amount) {
        account.withdraw(amount);
        System.out.println("Withdrew " + amount + " from " + account.getCustomer().getFullName() + "'s account");
    }

    public void transfer(Account from, Account to, double amount) {
        from.withdraw(amount);
        to.deposit(amount);
        System.out.println("Transferred " + amount + " from " 
            + from.getCustomer().getFullName() + " to " 
            + to.getCustomer().getFullName());
    }

    public void listAccounts() {
        for (Account account : accounts) {
            System.out.println(account.getCustomer().getFullName() + ": " + account.getBalance());
        }
    }

    public Account getAccountByCustomer(String fullName) {
        for (Account account : accounts) {
            if (account.getCustomer().getFullName().equals(fullName)) {
                return account;
            }
        }
        return null;
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}