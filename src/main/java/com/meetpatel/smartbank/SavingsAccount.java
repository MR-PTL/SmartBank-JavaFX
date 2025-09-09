package com.meetpatel.smartbank;

public class SavingsAccount extends BankAccount {
    private static final double MINIMUM_BALANCE = 100.0;

    public SavingsAccount(String holderName, double initialDeposit) {
        super(holderName, initialDeposit);
    }

    @Override
    public boolean withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }

        if ((balance - amount) >= MINIMUM_BALANCE) {
            balance -= amount;
            transactions.add(new Transaction("Withdraw", amount));
            System.out.println("Withdrew $" + amount + " from savings account.");
            return true;
        } else {
            throw new InsufficientBalanceException("Minimum balance of $" + MINIMUM_BALANCE + " must be maintained.");
     }
  }

}