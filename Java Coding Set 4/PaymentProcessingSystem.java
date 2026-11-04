interface Payment {
    void makePayment(double amount);
    void generateReceipt();
}

class CreditCardPayment implements Payment {
    private double amount;

    @Override
    public void makePayment(double amount) {
        this.amount = amount;
        System.out.printf("Credit card charged: %.2f%n", amount);
    }

    @Override
    public void generateReceipt() {
        System.out.printf("Credit card receipt: payment of %.2f completed.%n", amount);
    }
}

class UPIPayment implements Payment {
    private double amount;

    @Override
    public void makePayment(double amount) {
        this.amount = amount;
        System.out.printf("UPI transfer completed: %.2f%n", amount);
    }

    @Override
    public void generateReceipt() {
        System.out.printf("UPI receipt: transaction for %.2f recorded.%n", amount);
    }
}

class CashPayment implements Payment {
    private double amount;

    @Override
    public void makePayment(double amount) {
        this.amount = amount;
        System.out.printf("Cash received: %.2f%n", amount);
    }

    @Override
    public void generateReceipt() {
        System.out.printf("Cash receipt: %.2f received at the counter.%n", amount);
    }
}

public class PaymentProcessingSystem {
    public static void main(String[] args) {
        Payment[] payments = {
            new CreditCardPayment(),
            new UPIPayment(),
            new CashPayment()
        };
        double[] amounts = {1250.00, 799.50, 300.00};

        for (int i = 0; i < payments.length; i++) {
            payments[i].makePayment(amounts[i]);
            payments[i].generateReceipt();
            System.out.println();
        }
    }
}
