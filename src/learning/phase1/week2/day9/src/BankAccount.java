package learning.phase1.week2.day9.src;

/**
 * Models a bank account with simple deposit and withdrawal operations.
 */
public class BankAccount {
    private final String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double openingBalance) {
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC1001", 500);
        account.deposit(250);
        account.withdraw(120);
        System.out.println("Final balance = " + account.getBalance());
    }
}
