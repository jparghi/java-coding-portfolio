package learning.phase1.week2.day11.src;

/**
 * Buggy payment processor with an implementation missing the pay method.
 */
public class PaymentProcessorBug {
    public static void main(String[] args) {
        Payment bugPayment = new BugPayment();
        System.out.println(bugPayment.pay(500));
    }
}

class BugPayment implements Payment {
}
