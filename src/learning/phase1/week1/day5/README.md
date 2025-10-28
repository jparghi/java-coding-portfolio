# 🧮 Day 5 – 1D Arrays Fundamentals

You’ve mastered patterns — now let’s lay down the array groundwork. Arrays let you group related values and iterate with confidence. Today is about storing, traversing, and extracting insights from linear data sets.

---

## 🎯 Learning Goals

- ✅ Declare and initialize 1D arrays in multiple ways
- ✅ Traverse arrays with for/for-each loops
- ✅ Compute aggregates like sum, average, min, max
- ✅ Practice linear search and index-based reasoning

---

## 📘 Concept Review / Explanation

| Concept | Key Points | Common Slip |
| ------- | ---------- | ----------- |
| **Declaration** | `int[] nums = new int[5];` | Forgetting `new` keyword |
| **Initialization** | `{1, 2, 3}` literal vs. input using loops | Mixing array length with index |
| **Traversal** | Classic for loop uses `i < arr.length` | Going out of bounds (`<=`) |
| **For-each Loop** | Read-only traversal: `for (int n : arr)` | Trying to modify array via enhanced loop |

🔁 **Tip:** Always check `arr.length` instead of hardcoding boundaries.

---

## 💻 Working Example Programs

All working files reside under `src/` with package `learning.phase1.week1.day5`.

### ✅ 1️⃣ ArraySum.java – Compute Sum and Average

```java
package learning.phase1.week1.day5.src;

import java.util.Scanner;

public class ArraySum {
    /**
     * Reads user numbers into an array, then prints the sum and average.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("How many numbers? ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];
        int sum = 0;

        for (int i = 0; i < size; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
            sum += numbers[i];
        }

        double average = size == 0 ? 0 : (double) sum / size;
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
    }
}
```

### ✅ 2️⃣ ArrayMinMax.java – Track Extremes

```java
package learning.phase1.week1.day5.src;

public class ArrayMinMax {
    /**
     * Demonstrates scanning through an array to find min and max values.
     */
    public static void main(String[] args) {
        int[] scores = {72, 88, 95, 63, 91};
        int min = scores[0];
        int max = scores[0];

        for (int score : scores) {
            if (score < min) {
                min = score;
            }
            if (score > max) {
                max = score;
            }
        }

        System.out.println("Minimum score = " + min);
        System.out.println("Maximum score = " + max);
    }
}
```

### ✅ 3️⃣ LinearSearch.java – Locate an Element

```java
package learning.phase1.week1.day5.src;

import java.util.Scanner;

public class LinearSearch {
    /**
     * Performs a linear search and reports the index of the target.
     */
    public static void main(String[] args) {
        int[] data = {4, 7, 11, 18, 23, 31};

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter target to search: ");
        int target = scanner.nextInt();

        int foundIndex = -1;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex >= 0) {
            System.out.println("Target found at index " + foundIndex);
        } else {
            System.out.println("Target not present in the array.");
        }
    }
}
```

---

## 🪲 Bug Fix Exercises

1. **ArraySumBug.java** – Sum never resets between runs because the accumulator is declared outside the method.
2. **ArrayMinMaxBug.java** – Minimum is initialized with `Integer.MAX_VALUE` but the update condition is reversed.

Use print statements or debugger-style tracing to verify each index access.

---

## 🧠 Practice Challenges

- 📈 Implement an array to track daily stock prices and compute the best single buy/sell profit.
- 🔁 Reverse an array in place without using a second array.
- 🧮 Calculate frequency of each digit (0–9) appearing in a list of numbers.

---

## 🧘 Reflection Questions

- When do you prefer a for-each loop over an index-based loop?
- How do you avoid `ArrayIndexOutOfBoundsException` when handling user input size?
- What checks help you validate arrays before performing operations?

---
