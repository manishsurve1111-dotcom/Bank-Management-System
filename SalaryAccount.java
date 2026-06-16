package com.masstech.BankManagementSystem;

public class SalaryAccount extends Account
{
    public SalaryAccount(int accountNumber,String holderName,double balance)
    {
        super(accountNumber,holderName,balance,AccountType.SAVING);
    }



    @Override
    public double calculateInterestRate() {
        return 0;
    }
}
