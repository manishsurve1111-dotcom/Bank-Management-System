package com.masstech.BankManagementSystem;

public class SavingAccount extends Account{

    private static final double interestRate=0.02;

    private static final double minBalance=1000;

    public SavingAccount(int accountNumber,String holderName,double balance)
    {
        super(accountNumber,holderName,balance,AccountType.SAVING);
    }

    @Override
    public void withdraw(double amount) {
        if(balance - amount >= minBalance)
        {
            balance=balance - amount;
        }
        else
        {
            System.out.println("Minimum balance should be 1000");
        }
    }

    @Override
    public double calculateInterestRate() {
        return balance * interestRate;
    }


}
