/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bank;

/**
 *
 * @author Bismark Enoch
 */
public class Account {
    private String customerName;
    private int accountNumber;
    private double balance;
   
  public Account(String customerName, int accountNumber, double balance){
    this.customerName = customerName;
    this.accountNumber = accountNumber;
    this.balance = balance;
}
  public String getCustomerName(){
      return customerName;
  }
  public int getAccountNumber(){
      return accountNumber;
  }
  public double getBalance(){
      return balance;
  }
  public void setBalance(double balance){
      this.balance = balance;
  }
}

