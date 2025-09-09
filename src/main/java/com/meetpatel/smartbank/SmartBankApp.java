package com.meetpatel.smartbank;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class SmartBankApp extends Application {

    private ArrayList<BankAccount> accounts = new ArrayList<>();
    private TextArea displayArea = new TextArea();
    private ComboBox<String> accountListBox = new ComboBox<>();

    @Override
    public void start(Stage primaryStage) {
        System.out.println("JavaFX App Starting...");

        primaryStage.setTitle("SmartBank");

        // Input Fields
        TextField nameField = new TextField();
        nameField.setPromptText("Account Holder Name");

        TextField amountField = new TextField();
        amountField.setPromptText("Amount");

        ComboBox<String> accountTypeBox = new ComboBox<>();
        accountTypeBox.getItems().addAll("Savings", "Credit");
        accountTypeBox.setPromptText("Select Account Type");

        accountListBox.setPromptText("Select Existing Account");

        // Buttons
        Button createBtn = new Button("Open Account");
        Button depositBtn = new Button("Deposit");
        Button withdrawBtn = new Button("Withdraw");
        Button historyBtn = new Button("Show History");
        Button exportBtn = new Button("Export History");

        // Create Account
        createBtn.setOnAction(e -> {
            String name = nameField.getText();
            String type = accountTypeBox.getValue();
            if (name.isEmpty() || type == null) {
                display("Please enter name and select account type.");
                return;
            }
            BankAccount account;
            if (type.equals("Savings")) {
                account = new SavingsAccount(name, 0.0);
            } else {
                account = new CreditAccount(name, 0.0);
            }
            accounts.add(account);
            String label = account.accountNumber + " - " + account.getHolderName();
            accountListBox.getItems().add(label);
            accountListBox.setValue(label);
            display("Account opened:\n" + label);
        });

        // Deposit
        depositBtn.setOnAction(e -> {
            BankAccount account = getSelectedAccount();
            if (account != null) {
                try {
                    double amt = Double.parseDouble(amountField.getText());
                    account.deposit(amt);
                    display("Deposited $" + amt + " into #" + account.accountNumber);
                } catch (Exception ex) {
                    display("Invalid deposit: " + ex.getMessage());
                }
            }
        });

        // Withdraw
        withdrawBtn.setOnAction(e -> {
            BankAccount account = getSelectedAccount();
            if (account != null) {
                try {
                    double amt = Double.parseDouble(amountField.getText());
                    if (account.withdraw(amt)) {
                        display("Withdrew $" + amt + " from #" + account.accountNumber);
                    }
                } catch (InsufficientBalanceException ex) {
                    display("Withdrawal failed: " + ex.getMessage());
                } catch (IllegalArgumentException ex) {
                    display("Invalid withdrawal amount: " + ex.getMessage());
                } catch (Exception ex) {
                    display("Unexpected error: " + ex.getMessage());
                }
            }
        });

        // Show Transaction History
        historyBtn.setOnAction(e -> {
            BankAccount account = getSelectedAccount();
            if (account != null) {
                String history = "Transaction History for #" + account.accountNumber + ":\n" +
                                 account.getTransactionHistoryAsString();
                display(history);
            }
        });


        // Export History
        exportBtn.setOnAction(e -> {
            BankAccount account = getSelectedAccount();
            if (account != null) {
                try (FileWriter writer = new FileWriter("Account_" + account.accountNumber + "_History.txt")) {
                    for (Transaction t : account.transactions) {
                        writer.write(t.toString() + "\n");
                    }
                    display("Transaction history exported for account #" + account.accountNumber);
                } catch (IOException ex) {
                    display("Error exporting history: " + ex.getMessage());
                }
            }
        });

        VBox inputs = new VBox(5,
                nameField,
                accountTypeBox,
                accountListBox,
                amountField,
                new HBox(5, createBtn, depositBtn, withdrawBtn, historyBtn, exportBtn),
                displayArea);
        inputs.setStyle("-fx-padding: 10;");

        Scene scene = new Scene(inputs, 700, 450);
        primaryStage.setScene(scene);
        primaryStage.show();

        Platform.runLater(() -> {
            primaryStage.toFront();
            primaryStage.requestFocus();
        });
    }

    private void display(String msg) {
        displayArea.setText(msg + "\n");  
    
    }

    private BankAccount getSelectedAccount() {
        String selected = accountListBox.getValue();
        if (selected == null || accounts.isEmpty()) {
            display("Please select an account.");
            return null;
        }
        for (BankAccount acc : accounts) {
            if (selected.startsWith(String.valueOf(acc.accountNumber))) {
                return acc;
            }
        }
        display("Account not found.");
        return null;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
