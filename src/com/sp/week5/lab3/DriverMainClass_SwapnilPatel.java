package com.sp.week5.lab3;

import java.util.Scanner;

public class DriverMainClass_SwapnilPatel {

public static void main(String[] args) {
		
		// Scanner for simple console I/O
		Scanner scan = new Scanner(System.in);
		
		
		// --- Collect basic account details ---
		System.out.println("Please enter your account number: ");
		String accountNumber = scan.nextLine();
		
		System.out.println("Enter opening balance: ");
		double initialBalance = scan.nextDouble();
		
		// Create a savings account with a minimum balance rule
		SavingsAccount_SP savingsAccount = new SavingsAccount_SP(accountNumber, initialBalance);
		
		 // --- Deposit flow ---
		System.out.println("Enter deposit amount: ");
		double depositAmount = scan.nextDouble();
		savingsAccount.deposit(depositAmount);
		
		System.out.println("Balance after deposit: " + savingsAccount.getBalanceAmount());
		
				
		// --- First withdrawal attempt (may or may not succeed) ---
		System.out.println("Enter Withdraw amount: ");
		double withdrawalAmount = scan.nextDouble();
		
		double before = savingsAccount.getBalanceAmount();
		
		savingsAccount.withdraw(withdrawalAmount);
		
		double after = savingsAccount.getBalanceAmount();

		if (after != before) {
		    System.out.println("Balance after withdrawal: " + after);
		}
		
				
		// --- Keep prompting for a withdrawal until one succeeds ---
		while(true) {
			System.out.println("Enter Withdraw Amount ");
			double withdrawalAmount1 = scan.nextDouble();
			
			
			// Capture balance before/after to see if the withdrawal actually happened
			double b = savingsAccount.getBalanceAmount();
            savingsAccount.withdraw(withdrawalAmount1);
            double a = savingsAccount.getBalanceAmount();
            
            
            if (a != b) {
                System.out.println("New Balance After withdraw => " + a);
                break; // exit once a successful withdrawal occurs
            } else {
                System.out.println("Try a different amount.");
            }
		}
		
		scan.close();

	}
}
