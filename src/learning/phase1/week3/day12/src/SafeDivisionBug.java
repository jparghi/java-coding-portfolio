package learning.phase1.week3.day12.src;

import java.util.Scanner;

/**
 * Buggy division that swallows exceptions.
 */
public class SafeDivisionBug {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            int numerator = scanner.nextInt();
            int denominator = scanner.nextInt();
            System.out.println(numerator / denominator);
        } catch (Exception ex) {
            // ignored
        }
    }
}
