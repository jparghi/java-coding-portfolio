package learning.phase1.week2.day9.src;

/**
 * Buggy bank account where deposit never updates the actual balance.
 */
public class BankAccountBug {
    private final String accountNumber;
    private double balance;

    public BankAccountBug(String accountNumber, double openingBalance) {
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    public void deposit(double balance) {
        if (balance > 0) {
            balance = balance + balance;
        }
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccountBug account = new BankAccountBug("ACC1001", 500);
        account.deposit(250);
        System.out.println("Final balance = " + account.getBalance());
    }
}
