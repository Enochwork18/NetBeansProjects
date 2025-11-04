/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Bank;


import Bank.IllegelArgumentException;
import ank.Account;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Bismark Enoch
 */
public class Bank{
    private List<Account> accounts;
    
    public Bank(){
        accounts = new ArrayList<>();
    }
    public void createAccount(String customerName,int accountNumber, double initialDeposit) throws IllegelArgumentException{
        for(Account account : accounts){
            if(account.getAccountNumber() == accountNumber){
                throw new IllegelArgumentException("Account number already exists");
            }
        }
         Account newAccount = new Account(customerName, accountNumber, initialDeposit);
         accounts.add(newAccount);
    }
    public = void BankdrawMoney(int accountNumber, double amount){
        Account account = findAccount(accountNumber);
        if(account ==null){
            throw new IllegalArgumentException("Account not found");
        }
        if(account.getBalance() < amount){
            throw new IllegalArgumentException("Insufficient balance");
        }
        account.setBalance(account.getBalance() - amount);
    }
    public void depositMoney(int accountNumber, double amount){
        Account account = findAccount(accountNumber);
        if (account == null){
            throw new IllegalArgumentException("Account not found");
        }
        account.setBalance(account.getBalance() + amount);
    }
    private Account findAccount(int accountNumber){
        for(Account account : accounts){
            if(account.getAccountNumber() == accountNumber){
                return account;
            }
        }
        return null;
    }

    public void withdrawMoney(int i, double d) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}