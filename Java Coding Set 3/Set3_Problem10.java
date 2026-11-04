import java.util.ArrayList;
import java.util.List;

// Set 3 - Problem 10: E-Commerce Order Processing - Integrated OOP Challenge
public class Set3_Problem10 {

    static abstract class Payment {
        private static int counter = 1000;
        protected final int paymentId;
        protected final String customerName;
        protected String reference = "N/A";
        protected String status = "PENDING";
        protected double amountPaid;

        public Payment(String customerName) {
            this.paymentId = ++counter;
            this.customerName = customerName;
        }

        // Each payment type implements its own workflow
        public abstract void processPayment(double amount);

        // Overload: amount with a transaction reference.
        // It calls the overridden version, so the right workflow always runs.
        public void processPayment(double amount, String transactionRef) {
            this.reference = transactionRef;
            processPayment(amount);
        }

        protected boolean validAmount(double amount) {
            if (amount <= 0) {
                System.out.println("  Payment rejected: amount must be positive.");
                status = "FAILED";
                return false;
            }
            return true;
        }

        public void printSummary() {
            System.out.printf("  #%d | %-6s | %-18s | Ref: %-8s | Paid: %9.2f | %s%n",
                    paymentId, customerName, getClass().getSimpleName(), reference, amountPaid, status);
        }
    }

    static class CreditCardPayment extends Payment {
        private String cardNumber;

        public CreditCardPayment(String customerName, String cardNumber) {
            super(customerName);
            this.cardNumber = cardNumber;
        }

        @Override
        public void processPayment(double amount) {
            System.out.println("Credit card workflow for " + customerName + " (card ending "
                    + cardNumber.substring(cardNumber.length() - 4) + ")");
            if (!validAmount(amount)) return;
            double fee = amount * 0.02;                       // 2% card fee
            amountPaid = amount + fee;
            status = "SUCCESS";
            System.out.printf("  Charged %.2f including 2%% fee%n", amountPaid);
        }
    }

    static class UPIPayment extends Payment {
        private String upiId;

        public UPIPayment(String customerName, String upiId) {
            super(customerName);
            this.upiId = upiId;
        }

        @Override
        public void processPayment(double amount) {
            System.out.println("UPI workflow for " + customerName + " (" + upiId + ")");
            if (!validAmount(amount)) return;
            if (!upiId.contains("@")) {
                System.out.println("  Payment rejected: invalid UPI id.");
                status = "FAILED";
                return;
            }
            amountPaid = amount;                               // no fee
            status = "SUCCESS";
            System.out.printf("  UPI transfer of %.2f completed%n", amountPaid);
        }
    }

    static class NetBankingPayment extends Payment {
        private String bank;

        public NetBankingPayment(String customerName, String bank) {
            super(customerName);
            this.bank = bank;
        }

        @Override
        public void processPayment(double amount) {
            System.out.println("Net banking workflow for " + customerName + " (" + bank + ")");
            if (!validAmount(amount)) return;
            amountPaid = amount + 10;                          // flat Rs.10 charge
            status = "SUCCESS";
            System.out.printf("  Debited %.2f including flat fee of 10.00%n", amountPaid);
        }
    }

    public static void main(String[] args) {
        List<Payment> payments = new ArrayList<>();
        payments.add(new CreditCardPayment("Aamir", "4111111111111111"));
        payments.add(new UPIPayment("Sara", "sara@upi"));
        payments.add(new NetBankingPayment("Imran", "State Bank"));
        payments.add(new UPIPayment("Zoya", "zoya-upi"));      // invalid id
        payments.add(new CreditCardPayment("Bilal", "5500000000000004"));

        double[] amounts = { 2500, 1200, 8000, 500, -300 };

        // Polymorphic processing: every call goes through a Payment reference
        for (int i = 0; i < payments.size(); i++) {
            Payment p = payments.get(i);
            if (i % 2 == 0) p.processPayment(amounts[i]);                       // amount only
            else            p.processPayment(amounts[i], "TXN" + (100 + i));    // amount + reference
            System.out.println();
        }

        System.out.println("=========== TRANSACTION SUMMARY ===========");
        for (Payment p : payments) p.printSummary();
    }
}
