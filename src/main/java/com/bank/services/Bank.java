package com.bank.services;

import com.bank.models.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Customer> customers;
    private List<Account> accounts;

    public Bank() {
        customers = new ArrayList<>();
        accounts = new ArrayList<>();
        loadCustomersFromDat();
        loadAccountsFromTxt();
    }

    public void loadAccountsFromTxt() {
        File file = new File("accounts.txt");
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    String accId = parts[0];
                    String custId = parts[1];
                    String type = parts[2];
                    double balance = Double.parseDouble(parts[3]);

                    Account acc = null;
                    if (type.equals("Savings Account")) {
                        acc = new SavingsAccount(custId, 0);
                    } else if (type.equals("Current Account")) {
                        acc = new CurrentAccount(custId, 0);
                    } else if (type.equals("Loan Account")) {
                        acc = new LoanAccount(custId, 0);
                    } else if (type.equals("Fixed Deposit")) {
                        acc = new FixedDepositAccount(custId, 0);
                    }
                    
                    if (acc != null) {
                        acc.setAccountId(accId);
                        acc.setBalance(balance);
                        accounts.add(acc);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading accounts: " + e.getMessage());
        }
    }

    public void addCustomer(Customer c) {
        customers.add(c);
        saveCustomersToDat();
    }

    public void addAccount(Account a) {
        accounts.add(a);
        saveAccountsToTxt();
    }

    public List<Customer> getCustomers() { return customers; }
    public List<Account> getAccounts() { return accounts; }

    // POLYMORPHISM: Overloaded search method (by Account ID)
    public Account search(String accountId) {
        for (Account acc : accounts) {
            if (acc.getAccountId().equalsIgnoreCase(accountId)) {
                return acc;
            }
        }
        return null;
    }

    // POLYMORPHISM: Overloaded search method (by Customer ID and Account Type)
    public Account search(String customerId, String accountType) {
        for (Account acc : accounts) {
            if (acc.getCustomerId().equalsIgnoreCase(customerId) && 
                acc.getAccountType().equalsIgnoreCase(accountType)) {
                return acc;
            }
        }
        return null;
    }

    public Customer getCustomerById(String id) {
        for (Customer c : customers) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public void processTransaction(Transaction t) {
        logTransaction(t);
        saveAccountsToTxt();
    }

    // FILE HANDLING: using BufferedWriter to accounts.txt
    public void saveAccountsToTxt() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("accounts.txt"))) {
            for (Account acc : accounts) {
                bw.write(acc.getAccountId() + "," + acc.getCustomerId() + "," + 
                         acc.getAccountType() + "," + acc.getBalance());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving accounts: " + e.getMessage());
        }
    }

    // FILE HANDLING: using ObjectOutputStream to customers.dat
    public void saveCustomersToDat() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("customers.dat"))) {
            oos.writeObject(customers);
        } catch (IOException e) {
            System.err.println("Error saving customers: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadCustomersFromDat() {
        File file = new File("customers.dat");
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                customers = (List<Customer>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading customers: " + e.getMessage());
            }
        }
    }

    // FILE HANDLING: append transactions to transactions.log
    public void logTransaction(Transaction t) {
        try (FileWriter fw = new FileWriter("transactions.log", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(t.getFormattedDate() + " | " + t.getTransactionId() + " | " + 
                        t.getAccountId() + " | " + t.getType() + " | $" + t.getAmount());
        } catch (IOException e) {
            System.err.println("Error logging transaction: " + e.getMessage());
        }
    }

    // FILE HANDLING: export CSV reports using PrintWriter
    public String exportReport() {
        try {
            File exportFile = new File(System.getProperty("user.dir"), "report.csv");
            try (PrintWriter pw = new PrintWriter(exportFile)) {
                pw.println("Account ID,Customer ID,Type,Balance");
                for (Account acc : accounts) {
                    pw.println(acc.getAccountId() + "," + acc.getCustomerId() + "," + 
                               acc.getAccountType() + "," + acc.getBalance());
                }
                System.out.println("CSV export successful: " + exportFile.getAbsolutePath());
                return exportFile.getAbsolutePath();
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error exporting report: " + e.getMessage());
            return null;
        }
    }
}
