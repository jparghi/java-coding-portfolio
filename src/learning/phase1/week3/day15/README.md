# ⚡ Day 15 – Java 8+ Features (Streams, Lambdas, Optional)

Modern Java time! Harness functional-style pipelines, concise lambda expressions, and null-safe Optionals.

---

## 🎯 Learning Goals

- ✅ Build stream pipelines with map/filter/reduce
- ✅ Use lambda expressions to simplify anonymous classes
- ✅ Employ method references where readable
- ✅ Wrap nullable data in `Optional` to avoid `NullPointerException`

---

## 📘 Concept Review / Explanation

| Feature | Highlight | Pitfall |
| ------- | --------- | ------- |
| **Stream** | Fluent processing of collections | Forgetting terminal operation (`collect`, `forEach`) |
| **Lambda** | `(params) -> expression` shorthand | Capturing mutable external state |
| **Method Reference** | `Class::method` reuse | Overusing when lambda clearer |
| **Optional** | Express “value may be absent” | Calling `get()` without `isPresent()` |

🔄 **Pattern:** Source → Intermediate ops → Terminal op.

---

## 💻 Working Example Programs

All located in `src/` under package `learning.phase1.week3.day15`.

### ✅ 1️⃣ StreamBasics.java – Filter & Map

```java
package learning.phase1.week3.day15.src;

import java.util.List;

public class StreamBasics {
    /**
     * Demonstrates filtering and mapping a list of integers.
     */
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        int sumOfSquares = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .reduce(0, Integer::sum);

        System.out.println("Sum of squares of even numbers = " + sumOfSquares);
    }
}
```

### ✅ 2️⃣ LambdaSorter.java – Comparator with Lambda

```java
package learning.phase1.week3.day15.src;

import java.util.ArrayList;
import java.util.List;

public class LambdaSorter {
    /**
     * Uses a lambda expression to sort strings by length.
     */
    public static void main(String[] args) {
        List<String> words = new ArrayList<>(List.of("lambda", "stream", "api", "optional"));
        words.sort((left, right) -> Integer.compare(left.length(), right.length()));
        System.out.println(words);
    }
}
```

### ✅ 3️⃣ OptionalDemo.java – Avoid Null Checks

```java
package learning.phase1.week3.day15.src;

import java.util.Optional;

public class OptionalDemo {
    /**
     * Shows how Optional prevents null-related bugs.
     */
    public static void main(String[] args) {
        Optional<String> nickname = findNickname("alex");
        nickname.ifPresentOrElse(
                value -> System.out.println("Nickname: " + value),
                () -> System.out.println("No nickname found")
        );
    }

    public static Optional<String> findNickname(String user) {
        if ("alex".equalsIgnoreCase(user)) {
            return Optional.of("Ace");
        }
        return Optional.empty();
    }
}
```

---

## 🪲 Bug Fix Exercises

1. **StreamBasicsBug.java** – Stream pipeline missing terminal operation, resulting in no execution.
2. **OptionalDemoBug.java** – Calls `get()` without checking presence, throwing `NoSuchElementException`.

Ensure pipelines end with a terminal op and guard Optional access.

---

## 🧠 Practice Challenges

- 📊 Use streams to compute average score from a list of doubles.
- 🗃️ Group words by length using `Collectors.groupingBy`.
- 🔍 Chain Optionals to fetch nested properties safely.

---

## 🧘 Reflection Questions

- Which stream operations felt most natural to you?
- When is a lambda less readable than a method reference?
- How can Optional improve API design clarity?

---
