package learning.phase1.week3.day12.src;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Demonstrates safe division using try-catch-finally blocks.
 */
public class SafeDivision {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter numerator: ");
            int numerator = scanner.nextInt();
            System.out.print("Enter denominator: ");
            int denominator = scanner.nextInt();

            int result = divide(numerator, denominator);
            System.out.println("Result = " + result);
        } catch (InputMismatchException ex) {
            System.out.println("Please enter whole numbers only.");
        } catch (ArithmeticException ex) {
            System.out.println("Cannot divide by zero.");
        } finally {
            System.out.println("Division attempt finished.");
        }
    }

    public static int divide(int numerator, int denominator) {
        return numerator / denominator;
    }
}
