package learning.phase1.week1.day7.src;

import java.util.Scanner;

/**
 * Buggy palindrome checker that fails due to missing normalization and using ==.
 */
public class PalindromeCheckerBug {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String input = scanner.nextLine();

        String reversed = new StringBuilder(input).reverse().toString();
        if (input == reversed) {
            System.out.println("It is a palindrome!");
        } else {
            System.out.println("Not a palindrome.");
        }
    }
}
