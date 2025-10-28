package learning.phase1.week3.day14.src;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Buggy iterator usage removing before advancing properly.
 */
public class IteratorRemovalBug {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(10, 15, 20, 25));
        Iterator<Integer> iterator = numbers.iterator();

        while (iterator.hasNext()) {
            iterator.remove();
            Integer value = iterator.next();
            if (value % 2 != 0) {
                iterator.remove();
            }
        }

        System.out.println(numbers);
    }
}
