/*
*Name:Zalik Barasa Juma
*Reg No: J77-10594-2024
*Description: Program to manage different types of accounts
*/

import java.util.Scanner;

// Superclass
class BankAccount {
    double balance;
    
    public void deposit(double amount) {
        balance += amount;
    }
}

// Subclass
class SavingsAccount extends BankAccount {
    public void addInterest() {
        balance = balance + (balance * 0.05); // Add 5% interest
    }
}

// Main program
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // 1. Create SavingsAccount object
        SavingsAccount account = new SavingsAccount();
        
        // 2. Deposit amount from user
        System.out.print("Enter deposit amount: ");
        double amount = input.nextDouble();
        account.deposit(amount);
        
        // 3. Apply interest
        account.addInterest();
        
        // 4. Display final balance
        System.out.println("Final balance: $" + account.balance);
        
        input.close();
    }
}