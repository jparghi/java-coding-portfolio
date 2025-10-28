package learning.phase1.week1.day7.src;

import java.util.Scanner;

/**
 * Checks whether a string is a palindrome while ignoring spaces and casing.
 */
public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String input = scanner.nextLine();

        String cleaned = input.replaceAll("\\s+", "").toLowerCase();
        StringBuilder reversed = new StringBuilder(cleaned).reverse();

        if (cleaned.equals(reversed.toString())) {
            System.out.println("It is a palindrome!");
        } else {
            System.out.println("Not a palindrome.");
        }
    }
}
