/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banktest;

import java.util.HashMap;

/**
 *
 * @author Bismark Enoch
 */
  
class Bank {
    private HashMap<String, Account> accounts = new HashMap<>();

    public void createAccount(String accountNumber, String username, double balance) {
    
        if (accounts.containsKey(accountNumber)) {
            System.out.println("Account already exists.");
        } else {
            
            Account account = new Account(accountNumber, username, balance);
            accounts.put(accountNumber, account);
            System.out.println("Account created");
        }
    }

    public void deposit(String accountNumber, double depositAmount) {
     
        if (accounts.containsKey(accountNumber)) {
            Account account = accounts.get(accountNumber);
            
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

    public  static void main(String[] args) {
       
        Bank bank = new Bank();
        bank.createAccount("12345", "Enoch", 1000.0);
        bank.deposit("12345", 500.0);
        Account account = bank.getAccount("12345");
        if (account != null) {
            bank.displayAccountDetails(account);
        } else {
            System.out.println("Account not found");
        }
    }
}