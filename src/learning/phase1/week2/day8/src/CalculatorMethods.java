package learning.phase1.week2.day8.src;

import java.util.Scanner;

/**
 * Provides reusable arithmetic methods and demonstrates calling them.
 */
public class CalculatorMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double b = scanner.nextDouble();

        System.out.println("Sum = " + add(a, b));
        System.out.println("Difference = " + subtract(a, b));
        System.out.println("Product = " + multiply(a, b));
        System.out.println("Quotient = " + divide(a, b));
    }

    public static double add(double x, double y) {
        return x + y;
    }

    public static double subtract(double x, double y) {
        return x - y;
    }

    public static double multiply(double x, double y) {
        return x * y;
    }

    public static double divide(double x, double y) {
        if (y == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return x / y;
    }
}
