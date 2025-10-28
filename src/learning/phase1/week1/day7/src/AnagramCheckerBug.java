package learning.phase1.week1.day7.src;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Buggy anagram checker that misses normalization order.
 */
public class AnagramCheckerBug {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first word: ");
        String first = scanner.nextLine();
        System.out.print("Enter second word: ");
        String second = scanner.nextLine();

        char[] firstChars = first.replaceAll("\\s+", "").toCharArray();
        char[] secondChars = second.replaceAll("\\s+", "").toCharArray();

        Arrays.sort(firstChars);
        Arrays.sort(secondChars);

        if (Arrays.equals(firstChars, secondChars)) {
            System.out.println("They are anagrams!");
        } else {
            System.out.println("Not anagrams.");
        }
    }
}
