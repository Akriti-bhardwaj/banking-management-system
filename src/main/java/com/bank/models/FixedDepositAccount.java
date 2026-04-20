package com.bank.models;

// INHERITANCE: FixedDepositAccount extends Account
public class FixedDepositAccount extends Account {
    private static final double INTEREST_RATE = 0.07; // 7%

    public FixedDepositAccount(String customerId, double principal) {
        super(customerId, principal, "Fixed Deposit");
    }

    // POLYMORPHISM: Overriding calculateInterest method
    @Override
    public void calculateInterest() {
        double interest = balance * INTEREST_RATE;
        balance += interest;
        transactionHistory.add(new Transaction(accountId, "Interest", interest, "FD Interest Added (7%)"));
    }

    @Override
    public boolean withdraw(double amount) {
        // Pre-mature withdrawal penalty logic could be here
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            transactionHistory.add(new Transaction(accountId, "Withdrawal", amount, "FD Withdrawal"));
            return true;
        }
        return false;
    }
}
