package Question10;
//Represents a secure bank account using encapsulation rules.
class BankAccount {
    // Private field: Invisible to external classes, protecting data from direct tampering
    private double balance;

    public BankAccount(double initialBalance) {
        // Enforce rules even during initialization
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
        }
    }

    public void withdraw(double amount) {
        System.out.printf("Attempting to withdraw: $%.2f... ", amount);

        // Validation logic chain
        if (amount <= 0) {
            System.err.println("Transaction Denied: Withdrawal amount must be positive.");
        } else if (amount > this.balance) {
            System.err.println("Transaction Denied: Insufficient funds available.");
        } else {
            this.balance -= amount; // Execution occurs only if all checks pass
            System.out.printf("Success! New Balance: $%.2f%n", this.balance);
        }
    }

    public String getBalance() {
        return null;
    }
}

