/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bank;

public class  Main  {

    public static void main(String[] args) {
        Bank bank = new Bank();

        // Create accounts
        bank.createAccount("Alice", 123456, 1000);
        bank.createAccount("Bob", 987654, 500);

        // Deposit money
        bank.depositMoney(123456, 200);
        bank.depositMoney(987654, 300);

        // Withdraw money
        bank.withdrawMoney(123456, 100);
        bank.withdrawMoney(987654, 200);

        // Display account details
        displayAccountDetails(bank, 123456);
        displayAccountDetails(bank, 987654);
    }

    private static void displayAccountDetails(Bank bank, int accountNumber) {
        Account account = bank.findAccount(accountNumber);
        if (account != null) {
            System.out.println("Account Number: " + account.getAccountNumber());
            System.out.println("Customer Name: " + account.getCustomerName());
            System.out.println("Balance: $" + account.getBalance());
            System.out.println();
        } else {
            System.out.println("Account with number " + accountNumber + " not found.");
        }
    }
}
