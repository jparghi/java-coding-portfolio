package learning.phase1.week2.day8.src;

import java.util.Scanner;

/**
 * Buggy calculator where divide always returns zero.
 */
public class CalculatorMethodsBug {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double b = scanner.nextDouble();

        System.out.println("Quotient = " + divide(a, b));
    }

    public static double divide(double x, double y) {
        if (y == 0) {
            System.out.println("Warning: denominator is zero");
        }
        return 0;
    }
}
