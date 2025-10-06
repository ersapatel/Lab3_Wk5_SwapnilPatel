package com.sp.week5.lab3;

public class SavingsAccount_SP extends BankAccount_SP {

    private static final double MIN_BALANCE = 50.00;

    public SavingsAccount_SP(String accountNumber, double balance) {
		super(accountNumber, balance);
	}

    /**
     * Prevent withdrawals that would drop the balance below the minimum $50.
     * Prints a message and leaves the balance unchanged when rules fail.
     */
    @Override
    public void withdraw(double amount) {
    	// Basic validation
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }
        
        // Not enough money to cover the amount at all
        if (amount > getBalanceAmount()) {
            System.out.printf(
                "Insufficient funds — available: $%.2f, requested: $%.2f%n",
                getBalanceAmount(), amount
            );
            return;
        }
        
    	// Check the “after withdrawal” balance against the minimum rule
        double projected = getBalanceAmount() - amount;
        if (projected < MIN_BALANCE) {
            System.out.printf(
                "Withdrawal blocked: account must keep at least $%.2f. Current: $%.2f, attempted: $%.2f%n",
                MIN_BALANCE, getBalanceAmount(), amount
            );
            return;
        }
        
        // proceed with the actual withdrawal
        super.withdraw(amount);
    }
}
