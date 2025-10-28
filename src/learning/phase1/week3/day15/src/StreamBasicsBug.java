package learning.phase1.week3.day15.src;

import java.util.List;

/**
 * Buggy stream pipeline missing a terminal operation.
 */
public class StreamBasicsBug {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n);
    }
}
