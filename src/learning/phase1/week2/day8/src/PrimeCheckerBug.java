package learning.phase1.week2.day8.src;

import java.util.Scanner;

/**
 * Buggy prime checker: the loop starts at 1, so every number seems composite.
 */
public class PrimeCheckerBug {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        if (isPrime(number)) {
            System.out.println(number + " is prime.");
        } else {
            System.out.println(number + " is not prime.");
        }
    }

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0 && i != 1) {
                return false;
            }
        }
        return false;
    }
}
