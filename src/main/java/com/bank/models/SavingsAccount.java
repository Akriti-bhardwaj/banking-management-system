package com.bank.models;

// INHERITANCE: SavingsAccount extends Account
public class SavingsAccount extends Account {
    private static final double INTEREST_RATE = 0.04; // 4%

    public SavingsAccount(String customerId, double initialBalance) {
        super(customerId, initialBalance, "Savings Account");
    }

    // POLYMORPHISM: Overriding calculateInterest method
    @Override
    public void calculateInterest() {
        double interest = balance * INTEREST_RATE;
        balance += interest;
        transactionHistory.add(new Transaction(accountId, "Interest", interest, "Annual Interest Added (4%)"));
    }
}
