package learning.phase1.week2.day11.src;

/**
 * Demonstrates switching strategy at runtime using a Payment interface.
 */
public class PaymentProcessor {
    public static void main(String[] args) {
        Payment credit = new CreditCardPayment();
        Payment upi = new UpiPayment();

        processPayment(credit, 1200);
        processPayment(upi, 799);
    }

    private static void processPayment(Payment payment, double amount) {
        System.out.println(payment.pay(amount));
    }
}

interface Payment {
    String pay(double amount);
}

class CreditCardPayment implements Payment {
    @Override
    public String pay(double amount) {
        return "Paid " + amount + " via Credit Card";
    }
}

class UpiPayment implements Payment {
    @Override
    public String pay(double amount) {
        return "Paid " + amount + " via UPI";
    }
}
