package com.bank;
import com.bank.model.*;
import com.bank.service.BankService;
import java.time.LocalDate;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       Customer john = new Customer("John", "Doe", LocalDate.of(1990, 5, 12));
        SavingsAccount savings = new SavingsAccount(1000, john);
        CheckingAccount checking = new CheckingAccount(500, john);

        BankService bankService = new BankService();
        bankService.addAccount(savings);
        bankService.addAccount(checking);

        bankService.deposit(savings, 200);
        bankService.withdraw(checking, 100);
        bankService.transfer(savings, checking, 150);
        bankService.listAccounts();
    }
}
