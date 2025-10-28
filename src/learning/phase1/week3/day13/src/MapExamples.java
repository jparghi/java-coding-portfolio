package learning.phase1.week3.day13.src;

import java.util.HashMap;
import java.util.Map;

/**
 * Demonstrates counting word frequency using a HashMap.
 */
public class MapExamples {
    public static void main(String[] args) {
        String[] words = {"java", "code", "java", "interview"};
        Map<String, Integer> frequency = new HashMap<>();

        for (String word : words) {
            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
