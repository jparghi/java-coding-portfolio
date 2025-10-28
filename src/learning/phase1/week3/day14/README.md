# 🧮 Day 14 – Collections II (Iterators & Sorting)

Today you’ll level up collection handling with safe iteration patterns and sorting using `Comparable` and `Comparator`.

---

## 🎯 Learning Goals

- ✅ Use `Iterator` to remove elements safely
- ✅ Implement `Comparable` for natural ordering
- ✅ Apply `Comparator` for custom sort logic
- ✅ Understand stability and ordering guarantees

---

## 📘 Concept Review / Explanation

| Concept | Key Takeaway | Pitfall |
| ------- | ------------ | ------- |
| **Iterator** | Provides `hasNext()`/`next()` and safe removal | Calling `remove()` twice without `next()` |
| **Comparable** | Implement `compareTo` in class | Returning inconsistent values |
| **Comparator** | External strategy object for sorting | Forgetting to handle ties |
| **Collections.sort** | Uses natural or custom ordering | Sorting mutates list; copy if needed |

🧮 **Tip:** Keep `compareTo` consistent with `equals` to avoid subtle bugs.

---

## 💻 Working Example Programs

All in package `learning.phase1.week3.day14` under `src/`.

### ✅ 1️⃣ IteratorRemoval.java – Safe Deletion

```java
package learning.phase1.week3.day14.src;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorRemoval {
    /**
     * Uses Iterator.remove() to delete values safely.
     */
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(10, 15, 20, 25));
        Iterator<Integer> iterator = numbers.iterator();

        while (iterator.hasNext()) {
            Integer value = iterator.next();
            if (value % 2 != 0) {
                iterator.remove();
            }
        }

        System.out.println(numbers);
    }
}
```

### ✅ 2️⃣ SortingExample.java – Comparable Implementation

```java
package learning.phase1.week3.day14.src;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortingExample {
    /**
     * Sorts StudentScore objects using their natural ordering.
     */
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
```

### ✅ 3️⃣ ComparatorExample.java – Custom Sorting Logic

```java
package learning.phase1.week3.day14.src;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ComparatorExample {
    /**
     * Sorts strings by length, then alphabetically.
     */
    public static void main(String[] args) {
        List<String> words = new ArrayList<>(List.of("java", "collections", "map", "set"));

        words.sort(Comparator.comparingInt(String::length).thenComparing(String::compareTo));
        System.out.println(words);
    }
}
```

---

## 🪲 Bug Fix Exercises

1. **IteratorRemovalBug.java** – Calls `remove()` without checking `hasNext()`, skipping elements.
2. **SortingExampleBug.java** – `compareTo` subtracts scores causing overflow risk and wrong order.

Review iterator usage and rely on `Integer.compare` to stay safe.

---

## 🧠 Practice Challenges

- 🪙 Sort transactions by amount descending, then date ascending.
- 🧑‍💻 Order candidates by interview score, break ties by name.
- 🧳 Filter out luggage weights above a threshold using `Iterator`.

---

## 🧘 Reflection Questions

- When is it better to use `Comparator` instead of `Comparable`?
- How do you ensure sorting doesn’t mutate essential state?
- What debugging steps help when iteration skips or repeats elements?

---
