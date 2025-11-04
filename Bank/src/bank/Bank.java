/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bank;

import java.util.Scanner;

/**
 *
 * @author Bismark Enoch
 */
public class Bank {
     private String bankId;
      private String bankName;
     private String branch; 
     
 public Bank(String bankId, String bankName, String banch){
           this.bankId = bankId;
           this.bankName = bankName;
           this.branch = branch;
 }
    public void displayAccountDetails(Account account){
        System.out.println("Bank ID:" + bankId);
        System.out.println("Bank Name:" + bankName);
        System.out.println("'Branch:" + branch);
         account.displayAccountDetails();
    }
      public void withdraw(Account account, double amount){
          try{
              account.Wthdraw(amount);
              System.out.println("Withdrawal successful.");
          }catch(IllegalArgumentException e){
              System.out.println("Withdrawal failed:" + e.getMessage());
          }
      }
       public void deposit(Account account, double amount){
           try{
               account.deposit(amount);
               System.out.println("Deposit successful.");
           }catch(IllegalArgumentException e){
               System.out.println("Deposit failed:" + e.getMessage());
           }
      }

    Account createAcoount(String username, double balance) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
    /**
     * @param args the command line arguments
     */
  public class BankTest{
    public static void main(String[] args) {
        // TODO code application logic here
        try{
            Bank bank = new Bank("09155","My Bank","Main Branch");
             Scanner sanner = new Scanner(System.in);
             System.out.print("Enter username:");
             String username = scanner.nextLine();
             System.out.println("Enter opening balance:");
             double balance =
            Double.parseDouble(scanner.nextLine());
             
             Account account = bank.createAcoount(username,balance); 
             System.out.println("Choose a transaction:");
             System.out.println("1. Display Account Details");
             System.out.println("2.Withdraw");
             System.out.println("3. Deposit");
             int choice =
           Integer.parselnt(scanner.nextLine());
              switch (choice){
                  case 1:
              bank.displayAccountDetails(account);
                 break;
                  case 2:
              System.out.print("Enter withdrawal amount:");
s                double withdrawAmount = Double.perseDouble(sacnner.nextLine());
                    bank.withdraw(account, withdrawAmount);
                    break;
                  case 3:
                      System.out.print("Enter deposit amount");
                       double depositAmount=Double.perseDouble(sanner.nextLine());
                           bank.deposit(account, depositAmount);
                           break;
                  default:
                      System.out.println("invalid choice.");
              }
             }catch (NumberFormatException e)
             {
                 System.out.println("invalid input format.");
        }catch 
          (ArrayindexOutOfBoundsException e){
            System.out.println("insufficient command line arguments.");
        }
    }
}









