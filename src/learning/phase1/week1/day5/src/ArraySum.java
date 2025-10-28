package learning.phase1.week1.day5.src;

import java.util.Scanner;

/**
 * Reads integers from the user into an array and prints the sum and average.
 */
public class ArraySum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("How many numbers? ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];
        int sum = 0;

        for (int i = 0; i < size; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
            sum += numbers[i];
        }

        double average = size == 0 ? 0 : (double) sum / size;
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
    }
}
