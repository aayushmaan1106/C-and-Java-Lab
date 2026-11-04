// Set 3 - Problem 5: Banking System with Method Overriding
public class Set3_Problem05 {

    static class Account {
        protected int accountNumber;
        protected double balance;

        public Account(int accountNumber, double balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        public void deposit(double amount) {
            if (amount <= 0) {
                System.out.println("  Deposit rejected: amount must be positive.");
                return;
            }
            balance += amount;
            System.out.println("  Deposited " + amount);
        }

        // Overloaded deposit with a description
        public void deposit(double amount, String description) {
            if (amount <= 0) {
                System.out.println("  Deposit rejected: amount must be positive.");
                return;
            }
            balance += amount;
            System.out.println("  Deposited " + amount + " (" + description + ")");
        }

        public void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("  Withdrawal rejected: amount must be positive.");
            } else if (amount > balance) {
                System.out.println("  Withdrawal rejected: insufficient balance.");
            } else {
                balance -= amount;
                System.out.println("  Withdrew " + amount);
            }
        }

        public double calculateInterest() {
            return 0;   // plain accounts earn no interest
        }

        public void display() {
            System.out.println("  Account " + accountNumber + " balance: " + balance);
        }
    }

    static class SavingsAccount extends Account {
        private static final double MIN_BALANCE = 1000;
        private static final double INTEREST_RATE = 0.04;   // 4% per year

        public SavingsAccount(int accountNumber, double balance) {
            super(accountNumber, balance);
        }

        @Override
        public void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("  Withdrawal rejected: amount must be positive.");
            } else if (balance - amount < MIN_BALANCE) {
                System.out.println("  Withdrawal rejected: balance cannot fall below minimum " + MIN_BALANCE);
            } else {
                balance -= amount;
                System.out.println("  Withdrew " + amount);
            }
        }

        @Override
        public double calculateInterest() {
            return balance * INTEREST_RATE;
        }
    }

    static class CurrentAccount extends Account {
        private static final double OVERDRAFT_LIMIT = 5000;

        public CurrentAccount(int accountNumber, double balance) {
            super(accountNumber, balance);
        }

        @Override
        public void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("  Withdrawal rejected: amount must be positive.");
            } else if (balance - amount < -OVERDRAFT_LIMIT) {
                System.out.println("  Withdrawal rejected: overdraft limit of " + OVERDRAFT_LIMIT + " exceeded.");
            } else {
                balance -= amount;
                System.out.println("  Withdrew " + amount);
            }
        }
    }

    public static void main(String[] args) {
        // Challenge: array of Account references holding both account types
        Account[] accounts = {
            new SavingsAccount(1001, 5000),
            new CurrentAccount(2001, 2000)
        };
        String[] types = { "Savings", "Current" };

        for (int i = 0; i < accounts.length; i++) {
            System.out.println(types[i] + " account:");
            Account acc = accounts[i];

            acc.deposit(1000);
            acc.deposit(500, "Salary credit");
            acc.withdraw(5000);        // rule check differs per account type
            acc.withdraw(4000);
            acc.withdraw(-10);
            acc.display();
            System.out.println("  Interest: " + acc.calculateInterest());
            System.out.println();
        }
    }
}
