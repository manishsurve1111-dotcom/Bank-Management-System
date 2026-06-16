package com.masstech.BankManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class BankServices {

    private List<Account> accounts=new ArrayList<>();

    //create Account
    public void createAccount(Account account)
    {
        accounts.add(account);
        System.out.println("Account create Successful");
    }

    //find Account
    private Account findAccount(int accountNumber) throws AccoutNotFountException
    {
        for(Account account: accounts)
        {
            if(account.getAccountNumber() == accountNumber)
            {
                return  account;
            }
        }
        throw new AccoutNotFountException("Account Not Found :"+ accountNumber);
    }

    //deposit amount
    public void deposit(int accountNumber,double amount) throws AccoutNotFountException
    {
        Account account=findAccount(accountNumber);

        account.deposit(amount);
        
    }

    //withdraw amount
    public void withdraw(int accountNumber,double amount) throws  AccoutNotFountException
    {
        Account account=findAccount(accountNumber);

        account.withdraw(amount);
        System.out.println("Amount Withdraw Successful");
    }

    //view Account
    public void viewAccount(int accountNumber) throws AccoutNotFountException
    {
        Account account=findAccount(accountNumber);

        System.out.println(account);
    }

    //display All Accounts
    public void displayAllAccounts()
    {
        if(accounts.isEmpty())
        {
            System.out.println("Accounts Are not Available");
            return;
        }

        for(Account account : accounts)
        {
            System.out.println(account);
        }

    }

    //money transfer
    public void transfer(int senderAccNumber,int receiveAccNumber,double amount)
            throws  AccoutNotFountException
    {
        Account sender=findAccount(senderAccNumber);
        Account receiver=findAccount(receiveAccNumber);

        sender.withdraw(amount);
        receiver.deposit(amount);

        System.out.println("Money Transfer Successful....");
    }

    //monthly statement
    public void monthlyStatement(int accNo) throws AccoutNotFountException
    {
        System.out.println("=====Monthly Statement=======");

        Account account=findAccount(accNo);

        if(account.getAccountNumber() == account.getAccountNumber())
        {
            for(Account account1: accounts)
            {
                System.out.println(account1);
            }
        }

    }
}
