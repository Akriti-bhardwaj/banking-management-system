package com.bank.models;

// INHERITANCE: CurrentAccount extends Account
public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String customerId, double initialBalance) {
        super(customerId, initialBalance, "Current Account");
        this.overdraftLimit = 5000.0;
    }

    // POLYMORPHISM: Overriding calculateInterest method (Current accounts typically don't have interest)
    @Override
    public void calculateInterest() {
        // No interest for current accounts, maybe just a maintenance fee
        double fee = 50.0;
        if (balance >= fee) {
            balance -= fee;
            transactionHistory.add(new Transaction(accountId, "Fee", fee, "Monthly Maintenance Fee"));
        }
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance + overdraftLimit) >= amount) {
            balance -= amount;
            transactionHistory.add(new Transaction(accountId, "Withdrawal", amount, "Cash Withdrawal (Current)"));
            return true;
        }
        return false;
    }
}
