package com.masstech.BankManagementSystem;

import java.time.LocalDate;

public abstract class Account {

    protected int accountNumber;
    protected String holderName;
    protected double balance;

    protected AccountType accountType;
    protected LocalDate lastTransactionDate;

    public Account(int accountNumber,String holderName,double balance,AccountType accountType)
    {
        this.accountNumber=accountNumber;
        this.holderName=holderName;
        this.balance=balance;
        this.accountType=accountType;
        this.lastTransactionDate=lastTransactionDate;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public LocalDate getLastTransactionDate() {
        return lastTransactionDate;
    }

    public void setLastTransactionDate(LocalDate lastTransactionDate) {
        this.lastTransactionDate = lastTransactionDate;
    }

    public abstract double calculateInterestRate();

    public void deposit(double amount)
    {
        if(amount >= 0) {
            balance = balance + amount;
            lastTransactionDate = LocalDate.now();
            System.out.println("Deposit successful");
        }
        else {
            System.out.println("Enter Specefic Amount");
        }
    }

    public void withdraw(double amount)
    {
        if(amount <= balance)
        {
            balance=balance - amount;
            lastTransactionDate= LocalDate.now();
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    @Override
    public String toString() {
        return "Account Number = " + accountNumber +
                "\nHolder Name = " + holderName +
                "\nType = " + accountType +
                "\nBalance = " + balance +
                "\nLastTransactionDate :"+ lastTransactionDate;
    }

}
