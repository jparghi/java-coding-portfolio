package learning.phase1.week3.day14.src;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Sorts custom StudentScore objects using their natural ordering.
 */
public class SortingExample {
    public static void main(String[] args) {
        List<StudentScore> scores = new ArrayList<>();
        scores.add(new StudentScore("Alex", 85));
        scores.add(new StudentScore("Mira", 92));
        scores.add(new StudentScore("Ben", 78));

        Collections.sort(scores);
        System.out.println(scores);
    }
}

class StudentScore implements Comparable<StudentScore> {
    private final String name;
    private final int score;

    StudentScore(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public int compareTo(StudentScore other) {
        return Integer.compare(other.score, this.score);
    }

    @Override
    public String toString() {
        return name + "=" + score;
    }
}
