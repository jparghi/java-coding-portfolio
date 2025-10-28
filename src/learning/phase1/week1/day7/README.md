# 🔤 Day 7 – Strings, Palindromes & Anagrams

Strings rule interviews. Today you’ll manipulate characters, slice substrings, and compare words with surgical precision. Expect plenty of practice with built-in methods and algorithmic thinking.

---

## 🎯 Learning Goals

- ✅ Master essential String methods (`length`, `charAt`, `substring`, `equalsIgnoreCase`)
- ✅ Check palindromes and anagrams efficiently
- ✅ Understand immutability and when to use `StringBuilder`
- ✅ Debug whitespace and case-sensitivity issues

---

## 📘 Concept Review / Explanation

| Concept | Insight | Pitfall |
| ------- | ------- | ------- |
| **Immutability** | Strings never change in place; methods return new objects | Forgetting to assign the result |
| **Comparison** | Use `equals`/`equalsIgnoreCase` | Using `==` compares references |
| **Builder** | `StringBuilder` for repeated concatenation | Forgetting to call `toString()` at the end |
| **Normalization** | Remove spaces / adjust case before comparisons | Skipping cleanup leads to false mismatches |

✂️ **Workflow:** Normalize → Process → Compare.

---

## 💻 Working Example Programs

All working code lives in `src/` with package `learning.phase1.week1.day7`.

### ✅ 1️⃣ StringMethodsDemo.java – Tour of Core Methods

```java
package learning.phase1.week1.day7.src;

public class StringMethodsDemo {
    /**
     * Demonstrates fundamental String operations.
     */
    public static void main(String[] args) {
        String phrase = "Hello Java";

        System.out.println("Length: " + phrase.length());
        System.out.println("First char: " + phrase.charAt(0));
        System.out.println("Substring(0, 5): " + phrase.substring(0, 5));
        System.out.println("Lowercase: " + phrase.toLowerCase());
        System.out.println("Uppercase: " + phrase.toUpperCase());
        System.out.println("Contains 'Java'? " + phrase.contains("Java"));
    }
}
```

### ✅ 2️⃣ PalindromeChecker.java – Ignore Case & Spaces

```java
package learning.phase1.week1.day7.src;

import java.util.Scanner;

public class PalindromeChecker {
    /**
     * Checks if an input string is a palindrome after removing spaces and case.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String input = scanner.nextLine();

        String cleaned = input.replaceAll("\\s+", "").toLowerCase();
        StringBuilder reversed = new StringBuilder(cleaned).reverse();

        if (cleaned.equals(reversed.toString())) {
            System.out.println("It is a palindrome!");
        } else {
            System.out.println("Not a palindrome.");
        }
    }
}
```

### ✅ 3️⃣ AnagramChecker.java – Compare Character Counts

```java
package learning.phase1.week1.day7.src;

import java.util.Arrays;
import java.util.Scanner;

public class AnagramChecker {
    /**
     * Determines whether two strings are anagrams by sorting character arrays.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first word: ");
        String first = scanner.nextLine();
        System.out.print("Enter second word: ");
        String second = scanner.nextLine();

        char[] firstChars = first.replaceAll("\\s+", "").toLowerCase().toCharArray();
        char[] secondChars = second.replaceAll("\\s+", "").toLowerCase().toCharArray();

        Arrays.sort(firstChars);
        Arrays.sort(secondChars);

        if (Arrays.equals(firstChars, secondChars)) {
            System.out.println("They are anagrams!");
        } else {
            System.out.println("Not anagrams.");
        }
    }
}
```

---

## 🪲 Bug Fix Exercises

1. **PalindromeCheckerBug.java** – Uses `==` for comparison and forgets to strip spaces.
2. **AnagramCheckerBug.java** – Converts strings to arrays before lowercasing, causing mismatched casing.

Refactor to normalize inputs before applying comparisons.

---

## 🧠 Practice Challenges

- 🔁 Check if two strings are rotations of each other (`ABCD` vs `CDAB`).
- 📊 Count frequency of each vowel in a sentence.
- 🧵 Compress a string like `aaabbc` → `a3b2c1` using run-length encoding.

---

## 🧘 Reflection Questions

- What normalization steps prevent false negatives in string checks?
- When do you reach for `StringBuilder` vs. direct concatenation?
- Which bug today will you watch out for in future interviews?

---
