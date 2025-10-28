package learning.phase1.week3.day13.src;

import java.util.HashMap;
import java.util.Map;

/**
 * Buggy map example that ignores null when incrementing counts.
 */
public class MapExamplesBug {
    public static void main(String[] args) {
        String[] words = {"java", "code", "java", "interview"};
        Map<String, Integer> frequency = new HashMap<>();

        for (String word : words) {
            frequency.put(word, frequency.get(word) + 1);
        }

        System.out.println(frequency);
    }
}
