package com.bank.models;

// INHERITANCE: LoanAccount extends Account
public class LoanAccount extends Account {
    private static final double INTEREST_RATE = 0.08; // 8%

    public LoanAccount(String customerId, double loanAmount) {
        // Balance in loan account is negative initially
        super(customerId, -loanAmount, "Loan Account");
    }

    // POLYMORPHISM: Overriding calculateInterest method
    @Override
    public void calculateInterest() {
        if (balance < 0) {
            double interest = Math.abs(balance) * INTEREST_RATE;
            balance -= interest; // Increases the debt
            transactionHistory.add(new Transaction(accountId, "Interest", interest, "Loan Interest Charged (8%)"));
        }
    }
    
    // For Loan Accounts, withdrawal makes no sense. Paying back loan is a deposit.
    @Override
    public boolean withdraw(double amount) {
        return false; // Cannot withdraw from loan
    }
}
