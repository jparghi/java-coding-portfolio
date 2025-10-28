package learning.phase1.week3.day14.src;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Demonstrates sorting with a custom Comparator.
 */
public class ComparatorExample {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>(List.of("java", "collections", "map", "set"));

        words.sort(Comparator.comparingInt(String::length).thenComparing(String::compareTo));
        System.out.println(words);
    }
}
