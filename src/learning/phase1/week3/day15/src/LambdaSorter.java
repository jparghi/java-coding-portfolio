package learning.phase1.week3.day15.src;

import java.util.ArrayList;
import java.util.List;

/**
 * Uses a lambda expression to sort strings by length.
 */
public class LambdaSorter {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>(List.of("lambda", "stream", "api", "optional"));
        words.sort((left, right) -> Integer.compare(left.length(), right.length()));
        System.out.println(words);
    }
}
