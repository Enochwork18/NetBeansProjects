/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package banktest;
/**
 *
 * @author Bismark Enoch
 */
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
