package learning.phase1.week3.day13.src;

import java.util.HashSet;
import java.util.Set;

/**
 * Demonstrates using a HashSet to ensure uniqueness of entries.
 */
public class SetExamples {
    public static void main(String[] args) {
        Set<String> attendees = new HashSet<>();
        attendees.add("Ava");
        attendees.add("Noah");
        attendees.add("Ava");

        System.out.println("Total unique attendees = " + attendees.size());
        for (String name : attendees) {
            System.out.println(name);
        }
    }
}
