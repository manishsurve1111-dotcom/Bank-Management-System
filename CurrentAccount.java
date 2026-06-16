package com.masstech.BankManagementSystem;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class CurrentAccount extends Account{

    private boolean dormant;

    public CurrentAccount(int accountNumber,String holderName,double balance)
    {
        super(accountNumber,holderName,balance,AccountType.CURRENT);
    }


    private void checkDormant()
    {
        long days= ChronoUnit.DAYS.between(lastTransactionDate, LocalDate.now());

        if(days >= 15)
        {
            dormant=true;
        }
    }

    @Override
    public void withdraw(double amount) {

        checkDormant();

        if(dormant)
        {
            System.out.println("Dormant Account. Withdraw is Not Allowed");
            return;
        }
        super.withdraw(amount);

    }

    @Override
    public double calculateInterestRate() {
        return 0;
    }
}
