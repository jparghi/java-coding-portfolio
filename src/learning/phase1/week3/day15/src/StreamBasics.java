package learning.phase1.week3.day15.src;

import java.util.List;

/**
 * Demonstrates filtering and mapping operations using streams.
 */
public class StreamBasics {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        int sumOfSquares = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .reduce(0, Integer::sum);

        System.out.println("Sum of squares of even numbers = " + sumOfSquares);
    }
}
