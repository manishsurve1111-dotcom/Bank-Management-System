package com.masstech.BankManagementSystem;

import java.util.Scanner;
import java.util.Stack;

public class Main {

    public static void main(String args[]) throws AccoutNotFountException {

        Scanner sc=new Scanner(System.in);
        BankServices service=new BankServices();

        int choice;
        do {

            System.out.println("\n========== ABC BANK ==========");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Transfer Money");
            System.out.println("5. View Account Detail");
            System.out.println("6. Display All Accounts Details");
            System.out.println("7. Monthly Statement");
            System.out.println("8. Exit");
            System.out.print("Enter Choice : ");

            choice=sc.nextInt();

            try {

                switch (choice) {
                    case 1:
                        System.out.println("\nSelect Account Type");
                        System.out.println("1. Savings Account");
                        System.out.println("2. Current Account");
                        System.out.println("3. Salary Account");

                        int type = sc.nextInt();

                        System.out.print("Enter Account Number : ");
                        int accNo = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Holder Name : ");
                        String name = sc.nextLine();

                        System.out.print("Enter Balance : ");
                        double balance = sc.nextDouble();

                        switch (type) {
                            case 1:
                                service.createAccount(new SavingAccount(accNo, name, balance));
                                break;

                            case 2:
                                service.createAccount(new CurrentAccount(accNo, name, balance));
                                break;

                            case 3:
                                service.createAccount(new SavingAccount(accNo, name, balance));
                                break;

                            default:
                                System.out.println("Invalid Account Type...");
                        }
                        break;

                    case 2:
                        System.out.println("Enter Account Number :");
                        accNo = sc.nextInt();

                        System.out.println("Enter Amount :");
                        double amount = sc.nextDouble();

                        service.deposit(accNo, amount);
                        break;

                    case 3:
                        System.out.println("Enter Account Number :");
                        accNo = sc.nextInt();

                        System.out.println("Enter Amount :");
                        amount = sc.nextDouble();

                        service.withdraw(accNo, amount);
                        break;

                    case 4:
                        System.out.println("Enter Sender Account Number :");
                        int sender = sc.nextInt();

                        System.out.println("Enter Receiver Account Number :");
                        int receiver = sc.nextInt();

                        System.out.println("Enter Amount to transfer:");
                        double tAmount = sc.nextDouble();

                        service.transfer(sender, receiver, tAmount);
                        break;

                    case 5:
                        System.out.println("Enter Account Number :");
                        accNo = sc.nextInt();

                        service.viewAccount(accNo);
                        break;

                    case 6:
                        service.displayAllAccounts();
                        break;

                    case 7:
                        System.out.println("Enter Account Number :");
                        accNo=sc.nextInt();
                        service.monthlyStatement(accNo);
                        break;

                    case 8:

                        System.out.println("Thank You For Banking With Us");
                        break;

                    default:

                        System.out.println("Invalid Choice");

                }
            }
            catch (AccoutNotFountException e)
            {
              System.out.println(e.getMessage());
            }
        }
        while (choice != 8);

        sc.close();

    }
}
