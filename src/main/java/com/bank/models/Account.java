package com.bank.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class Account implements Serializable {
    private static final long serialVersionUID = 1L;
    
    protected String accountId;
    protected String customerId;
    protected double balance;
    protected List<Transaction> transactionHistory;
    protected String accountType;

    public Account(String customerId, double initialBalance, String accountType) {
        this.accountId = "ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.customerId = customerId;
        this.balance = initialBalance;
        this.accountType = accountType;
        this.transactionHistory = new ArrayList<>();
        
        if (initialBalance > 0) {
            transactionHistory.add(new Transaction(this.accountId, "Deposit", initialBalance, "Initial Deposit"));
        }
    }

    public String getAccountId() { return accountId; }
    public String getCustomerId() { return customerId; }
    public double getBalance() { return balance; }
    public String getAccountType() { return accountType; }
    public List<Transaction> getTransactionHistory() { return transactionHistory; }

    public void setAccountId(String accountId) { this.accountId = accountId; }
    public void setBalance(double balance) { this.balance = balance; }

    // POLYMORPHISM: Overloaded deposit method (Cash)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add(new Transaction(accountId, "Deposit", amount, "Cash Deposit"));
        }
    }

    // POLYMORPHISM: Overloaded deposit method (Cheque)
    public void deposit(double amount, String chequeNumber) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add(new Transaction(accountId, "Deposit", amount, "Cheque Deposit (No: " + chequeNumber + ")"));
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            transactionHistory.add(new Transaction(accountId, "Withdrawal", amount, "Cash Withdrawal"));
            return true;
        }
        return false;
    }

    public void addTransaction(Transaction t) {
        this.transactionHistory.add(t);
    }

    // POLYMORPHISM: Abstract method to be overridden by subclasses
    public abstract void calculateInterest();

    @Override
    public String toString() {
        return accountType + " - " + accountId + " (Bal: $" + String.format("%.2f", balance) + ")";
    }
}
