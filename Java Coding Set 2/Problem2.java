// Problem 2: Bank Account with Constructor Overloading
public class Problem2 {

    static class BankAccount {
        private int accountNumber;
        private String holderName;
        private double balance;

        // Constructor 1: zero balance
        public BankAccount(int accountNumber, String holderName) {
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            this.balance = 0;
        }

        // Constructor 2: opening balance
        public BankAccount(int accountNumber, String holderName, double openingBalance) {
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            this.balance = openingBalance < 0 ? 0 : openingBalance;
        }

        public void deposit(double amount) {
            if (amount <= 0) {
                System.out.println("Deposit rejected: amount must be positive.");
                return;
            }
            balance += amount;
            System.out.println("Deposited " + amount + " into account " + accountNumber);
        }

        public void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Withdrawal rejected: amount must be positive.");
            } else if (amount > balance) {
                System.out.println("Withdrawal rejected: insufficient balance.");
            } else {
                balance -= amount;
                System.out.println("Withdrew " + amount + " from account " + accountNumber);
            }
        }

        public void displayBalance() {
            System.out.println("Account " + accountNumber + " (" + holderName + ") balance: " + balance);
        }
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(1001, "Aamir");
        BankAccount a2 = new BankAccount(1002, "Sara", 5000);

        a1.deposit(2000);
        a2.withdraw(1500);

        // Extra checks for rejected transactions
        a1.withdraw(5000);
        a2.deposit(-100);

        System.out.println("\nUpdated balances:");
        a1.displayBalance();
        a2.displayBalance();
    }
}
