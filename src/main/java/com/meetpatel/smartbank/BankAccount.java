package com.meetpatel.smartbank;

import java.util.ArrayList;

public class BankAccount {
    public int accountNumber;
    protected double balance;
    private String holderName;
    private static int nextAccountNumber = 1000;

    // Track transactions
    protected ArrayList<Transaction> transactions = new ArrayList<>();

    // Constructor
    public BankAccount(String holderName, double initialDeposit) {
        this.accountNumber = nextAccountNumber++;
        this.holderName = holderName;
        this.balance = initialDeposit;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add(new Transaction("Deposit", amount));
            System.out.println("Deposited $" + amount + " successfully.");
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Withdraw method
    public boolean withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }

        if (balance >= amount) {
            balance -= amount;
            transactions.add(new Transaction("Withdraw", amount));
            System.out.println("Withdrew $" + amount + " successfully.");
            return true;
        } else {
            throw new InsufficientBalanceException("Insufficient funds for withdrawal.");
        }
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + holderName);
        System.out.println("Balance: $" + balance);
    }

    // Display transaction history
    public String getTransactionHistoryAsString() {
        if (transactions.isEmpty()) {
            return "No transactions found.";
        }
        StringBuilder sb = new StringBuilder();
        for (Transaction t : transactions) {
            sb.append(t.toString()).append("\n");
        }
        return sb.toString();
    
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Getter for account holder name
    public String getHolderName() {
        return holderName;
    }
}
