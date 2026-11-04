class BankAccount {
    private final String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new IllegalStateException("Insufficient balance.");
        }
        balance -= amount;
        System.out.printf("Withdrawal successful from account %s. Balance: %.2f%n", accountNumber, balance);
    }

    public double getBalance() {
        return balance;
    }
}

public class BankAccountWithdrawal {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("AC1001", 5000.00);
        double[] withdrawals = {1500.00, 4000.00, -100.00};

        for (double amount : withdrawals) {
            try {
                account.withdraw(amount);
            } catch (IllegalArgumentException | IllegalStateException exception) {
                System.out.println("Withdrawal failed: " + exception.getMessage());
            } finally {
                System.out.printf("Current balance: %.2f%n%n", account.getBalance());
            }
        }
    }
}
