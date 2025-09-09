package com.meetpatel.smartbank;

public class CreditAccount extends BankAccount {
    private static final double CREDIT_LIMIT = -500.0; // Allow overdraft up to -500

    public CreditAccount(String holderName, double initialDeposit) {
        super(holderName, initialDeposit);
    }

    @Override
    public boolean withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }

        if ((balance - amount) >= CREDIT_LIMIT) {
            balance -= amount;
            transactions.add(new Transaction("Withdraw", amount));
            System.out.println("Withdrew $" + amount + " from credit account.");
            return true;
        } else {
            throw new InsufficientBalanceException("Credit limit exceeded.");
        }
    }
}

