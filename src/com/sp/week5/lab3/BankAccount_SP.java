package com.sp.week5.lab3;

public class BankAccount_SP {

    private final String accountNumber;
    protected double balance;

    /**
     * Construct a new bank account.
     *
     * @param accountNumber non-empty string
     * @param openingBalance must be > 0
     * @throws IllegalArgumentException if inputs are invalid
     */
    public BankAccount_SP(String accountNumber, double openingBalance) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (openingBalance <= 0.0) {
            throw new IllegalArgumentException("Opening balance must be greater than zero.");
        }

        this.accountNumber = accountNumber.trim();
        this.balance = openingBalance;
    }

    /**
     * Add funds to the account.
     * @param amount must be > 0
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Credit amount must be positive.");
        }
        this.balance += amount;
    }

    /**
     * withdraw funds from the account.
     * @param amount must be > 0 and <= current balance
     */
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Debit amount must be positive.");
        }
        this.balance -= amount;
    }

    /** Current balance. */
    public double getBalanceAmount() {
        return this.balance;
    }
    
    /** Account Number  */
    public String getAccountNumber() {
        return this.accountNumber;
    }
}
