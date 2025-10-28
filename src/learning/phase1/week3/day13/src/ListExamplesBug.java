package learning.phase1.week3.day13.src;

import java.util.ArrayList;
import java.util.List;

/**
 * Buggy list example removing items inside enhanced for loop.
 */
public class ListExamplesBug {
    public static void main(String[] args) {
        List<String> tasks = new ArrayList<>();
        tasks.add("Practice arrays");
        tasks.add("Review OOP");
        tasks.add("Solve coding challenge");

        for (String task : tasks) {
            if (task.contains("Review")) {
                tasks.remove(task);
            }
        }

        System.out.println(tasks);
    }
}
