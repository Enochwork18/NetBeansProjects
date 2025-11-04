/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bank;

/**
 *
 * @author Bismark Enoch
 */
package banktest;

import java.util.HashMap;

import java.util.HashMap;

class Account {
    private String accountNumber;
    private String username;
    private double balance;

    public Account(String accountNumber, String username, double balance) {
        this.accountNumber = accountNumber;
        this.username = username;
        setBalance(balance); // Use the setter for balance to ensure proper initialization
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getUsername() {
        return username;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }
        this.balance = balance;
    }
}

class Bank {
    private HashMap<String, Account> accounts = new HashMap<>();

    public void createAccount(String accountNumber, String username, double balance) {
        // Check if the account number already exists
        if (accounts.containsKey(accountNumber)) {
            System.out.println("Account already exists.");
        } else {
            // Create a new account and add it to the HashMap
            Account account = new Account(accountNumber, username, balance);
            accounts.put(accountNumber, account);
            System.out.println("Account created");
        }
    }

    public void deposit(String accountNumber, double depositAmount) {
        // Check if the account exists
        if (accounts.containsKey(accountNumber)) {
            Account account = accounts.get(accountNumber);
            // Update the account balance using the setter
            account.setBalance(account.getBalance() + depositAmount);
            System.out.println("Deposit successful. New balance: " + account.getBalance());
        } else {
            System.out.println("Account not found");
        }
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public void displayAccountDetails(Account account) {
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Username: " + account.getUsername());
        System.out.println("Balance: " + account.getBalance());
    }
}

public class BankTest {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Missing command");
            return;
        }

        Bank bank = new Bank();
        String command = args[0];

        try {
            switch (command) {
                case "create":
                    if (args.length != 4) {
                        throw new IllegalArgumentException("Usage: create <accountNumber> <username> <balance>");
                    }
                    String accountNumber = args[1];
                    String username = args[2];
                    double balance = Double.parseDouble(args[3]);
                    bank.createAccount(accountNumber, username, balance);
                    break;

                case "deposit":
                    if (args.length != 3) {
                        throw new IllegalArgumentException("Usage: deposit <accountNumber> <amount>");
                    }
                    accountNumber = args[1];
                    double depositAmount = Double.parseDouble(args[2]);
                    bank.deposit(accountNumber, depositAmount);
                    break;

                case "display":
                    if (args.length != 2) {
                        throw new IllegalArgumentException("Usage: display <accountNumber>");
                    }
                    accountNumber = args[1];
                    Account account = bank.getAccount(accountNumber);
                    if (account != null) {
                        bank.displayAccountDetails(account);
                    } else {
                        System.out.println("Account not found");
                    }
                    break;

                default:
                    throw new IllegalArgumentException("Invalid command");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
