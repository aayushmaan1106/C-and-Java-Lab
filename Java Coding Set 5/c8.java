public class c8 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();
        Runnable task = () -> account.withdraw(7000);

        Thread t1 = new Thread(task, "Customer-1");
        Thread t2 = new Thread(task, "Customer-2");
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Remaining balance: Rs. " + account.getBalance());
    }
}

class BankAccount {
    private int balance = 10000;

    synchronized void withdraw(int amount) {
        String name = Thread.currentThread().getName();
        System.out.println(name + " wants to withdraw Rs. " + amount);
        if (balance >= amount) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                return;
            }
            balance -= amount;
            System.out.println(name + " withdrawal successful.");
        } else {
            System.out.println(name + " withdrawal failed: insufficient balance.");
        }
    }

    synchronized int getBalance() {
        return balance;
    }
}
