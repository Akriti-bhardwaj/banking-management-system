package com.bank;

import com.bank.models.*;
import com.bank.services.Bank;
import com.bank.ui.Dashboard;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    
    private Bank bank;

    @Override
    public void start(Stage primaryStage) {
        bank = new Bank();

        // Check if data already exists, if not, preload 5 sample accounts so app looks alive
        if (bank.getCustomers().isEmpty()) {
            preloadSampleData();
        }

        Dashboard dashboard = new Dashboard(bank);
        
        primaryStage.setTitle("Banking Management System - Modern UI");
        primaryStage.setScene(dashboard.getScene());
        primaryStage.setMinWidth(1000);
        primaryStage.setMinHeight(700);
        primaryStage.show();
    }

    private void preloadSampleData() {
        System.out.println("Preloading 5 sample accounts...");
        
        Customer c1 = new Customer("Alex Johnson", "alex@example.com", "1234567890");
        Customer c2 = new Customer("Sarah Williams", "sarah@example.com", "0987654321");
        Customer c3 = new Customer("Michael Brown", "mike@example.com", "5556667777");
        
        bank.addCustomer(c1);
        bank.addCustomer(c2);
        bank.addCustomer(c3);

        Account a1 = new SavingsAccount(c1.getId(), 5000.0);
        Account a2 = new CurrentAccount(c2.getId(), 12000.0);
        Account a3 = new FixedDepositAccount(c3.getId(), 25000.0);
        Account a4 = new LoanAccount(c1.getId(), 50000.0);
        Account a5 = new SavingsAccount(c2.getId(), 1500.0);

        bank.addAccount(a1);
        bank.addAccount(a2);
        bank.addAccount(a3);
        bank.addAccount(a4);
        bank.addAccount(a5);
        
        System.out.println("Sample data preloaded successfully.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
