package learning.phase1.week1.day5.src;

import java.util.Scanner;

/**
 * Performs linear search on an integer array and reports the found index.
 */
public class LinearSearch {
    public static void main(String[] args) {
        int[] data = {4, 7, 11, 18, 23, 31};

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter target to search: ");
        int target = scanner.nextInt();

        int foundIndex = -1;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex >= 0) {
            System.out.println("Target found at index " + foundIndex);
        } else {
            System.out.println("Target not present in the array.");
        }
    }
}
