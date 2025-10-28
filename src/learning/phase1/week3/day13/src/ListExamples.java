package learning.phase1.week3.day13.src;

import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates ArrayList operations including add, get, and remove.
 */
public class ListExamples {
    public static void main(String[] args) {
        List<String> tasks = new ArrayList<>();
        tasks.add("Practice arrays");
        tasks.add("Review OOP");
        tasks.add("Solve coding challenge");

        System.out.println("First task: " + tasks.get(0));
        tasks.remove("Review OOP");

        for (String task : tasks) {
            System.out.println("Task -> " + task);
        }
    }
}
