# 🧺 Day 13 – Collections I (List, Set, Map Basics)

Data structures time! You’ll store, deduplicate, and map data efficiently using the Java Collections Framework.

---

## 🎯 Learning Goals

- ✅ Use `ArrayList` for ordered, indexed storage
- ✅ Use `HashSet` for uniqueness
- ✅ Use `HashMap` for key-value associations
- ✅ Iterate collections with for-each and iterators safely

---

## 📘 Concept Review / Explanation

| Collection | Ideal Use | Pitfall |
| ---------- | --------- | ------- |
| **List** | Ordered items, duplicates allowed | Removing while iterating without iterator |
| **Set** | Unique elements, no order guarantee | Assuming insertion order preserved |
| **Map** | Key → Value lookup | Forgetting null restrictions for keys/values |
| **Iterator** | Safe removal during traversal | Modifying structure outside iterator |

🧠 **Mnemonic:** List = order, Set = uniqueness, Map = relationships.

---

## 💻 Working Example Programs

All located in `src/` under package `learning.phase1.week3.day13`.

### ✅ 1️⃣ ListExamples.java – ArrayList Operations

```java
package learning.phase1.week3.day13.src;

import java.util.ArrayList;
import java.util.List;

public class ListExamples {
    /**
     * Demonstrates adding, accessing, and removing elements from an ArrayList.
     */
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
```

### ✅ 2️⃣ SetExamples.java – HashSet for Uniqueness

```java
package learning.phase1.week3.day13.src;

import java.util.HashSet;
import java.util.Set;

public class SetExamples {
    /**
     * Eliminates duplicates using a HashSet.
     */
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
```

### ✅ 3️⃣ MapExamples.java – Key-Value Lookup

```java
package learning.phase1.week3.day13.src;

import java.util.HashMap;
import java.util.Map;

public class MapExamples {
    /**
     * Demonstrates using a HashMap for word frequency counting.
     */
    public static void main(String[] args) {
        String[] words = {"java", "code", "java", "interview"};
        Map<String, Integer> frequency = new HashMap<>();

        for (String word : words) {
            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
```

---

## 🪲 Bug Fix Exercises

1. **ListExamplesBug.java** – Removes items inside enhanced for-loop, causing `ConcurrentModificationException`.
2. **MapExamplesBug.java** – Uses `frequency.get(word) + 1` without checking for null first.

Apply iterator-based removal and null-safe updates.

---

## 🧠 Practice Challenges

- 🗒️ Build a to-do list manager with commands add/remove/list.
- 🧮 Count character occurrences in a sentence using `Map<Character, Integer>`.
- 🎟️ Track unique visitor IDs using a `Set`.

---

## 🧘 Reflection Questions

- Which collection best fits ordered data with duplicates?
- How do you avoid concurrent modification issues?
- What scenarios call for a `LinkedHashMap` vs. `HashMap`?

---
