package learning.phase1.week3.day14.src;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Buggy compareTo implementation that subtracts scores and reverses order incorrectly.
 */
public class SortingExampleBug {
    public static void main(String[] args) {
        List<StudentScoreBug> scores = new ArrayList<>();
        scores.add(new StudentScoreBug("Alex", 85));
        scores.add(new StudentScoreBug("Mira", 92));
        scores.add(new StudentScoreBug("Ben", 78));

        Collections.sort(scores);
        System.out.println(scores);
    }
}

class StudentScoreBug implements Comparable<StudentScoreBug> {
    private final String name;
    private final int score;

    StudentScoreBug(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public int compareTo(StudentScoreBug other) {
        return this.score - other.score;
    }

    @Override
    public String toString() {
        return name + "=" + score;
    }
}
