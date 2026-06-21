package Question10;

public class Main {
    public static void main(String[] args) {
        // Initialize an account with a $500.00 starting balance
        BankAccount account = new BankAccount(500.00);
        System.out.println("Initial Balance: $" + account.getBalance());
        System.out.println("------------------------------------------");

        // Test Case 1: Valid withdrawal
        account.withdraw(150.00);

        // Test Case 2: Overdraft attempt (Invalid)
        account.withdraw(400.00);

        // Test Case 3: Negative amount input (Invalid)
        account.withdraw(-50.00);

        System.out.println("------------------------------------------");
        System.out.println("Final Account Balance: $" + account.getBalance());
    }
}
