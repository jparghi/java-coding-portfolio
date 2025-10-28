# 🚨 Day 12 – Exception Handling & File I/O

We’re entering robustness territory. Today you’ll guard against runtime crashes, throw meaningful exceptions, and touch real files.

---

## 🎯 Learning Goals

- ✅ Wrap risky code with try–catch–finally
- ✅ Propagate exceptions using `throws`
- ✅ Create and use custom exception classes
- ✅ Read/write simple text files safely

---

## 📘 Concept Review / Explanation

| Concept | Key Point | Pitfall |
| ------- | --------- | ------- |
| **Checked vs. Unchecked** | Checked must be handled or declared | Catching `Exception` blindly |
| **try-with-resources** | Auto-closes resources implementing `AutoCloseable` | Forgetting to close streams |
| **Custom Exceptions** | Extend `Exception` or `RuntimeException` | Skipping useful message/constructors |
| **Finally Block** | Runs regardless of success/failure | Relying on it for returns (discouraged) |

🛡️ **Rule:** Handle only what you can recover from; otherwise propagate.

---

## 💻 Working Example Programs

Source files live in `src/` package `learning.phase1.week3.day12`.

### ✅ 1️⃣ SafeDivision.java – Handling `ArithmeticException`

```java
package learning.phase1.week3.day12.src;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SafeDivision {
    /**
     * Demonstrates try-catch-finally for safe user input division.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter numerator: ");
            int numerator = scanner.nextInt();
            System.out.print("Enter denominator: ");
            int denominator = scanner.nextInt();

            int result = divide(numerator, denominator);
            System.out.println("Result = " + result);
        } catch (InputMismatchException ex) {
            System.out.println("Please enter whole numbers only.");
        } catch (ArithmeticException ex) {
            System.out.println("Cannot divide by zero.");
        } finally {
            System.out.println("Division attempt finished.");
        }
    }

    public static int divide(int numerator, int denominator) {
        return numerator / denominator;
    }
}
```

### ✅ 2️⃣ FileReaderDemo.java – Try-with-Resources

```java
package learning.phase1.week3.day12.src;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileReaderDemo {
    /**
     * Writes a sample file and reads it back using try-with-resources.
     */
    public static void main(String[] args) {
        Path path = Path.of("sample_day12.txt");
        try {
            Files.writeString(path, "Learning Java exception handling!\nKeep practicing.");
            try (var reader = Files.newBufferedReader(path)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }
        } catch (IOException ex) {
            System.out.println("File error: " + ex.getMessage());
        }
    }
}
```

### ✅ 3️⃣ CustomExceptionDemo.java – Throwing Your Own

```java
package learning.phase1.week3.day12.src;

public class CustomExceptionDemo {
    /**
     * Showcases throwing and catching a custom checked exception.
     */
    public static void main(String[] args) {
        try {
            validateScore(120);
        } catch (InvalidScoreException ex) {
            System.out.println("Validation failed: " + ex.getMessage());
        }
    }

    public static void validateScore(int score) throws InvalidScoreException {
        if (score < 0 || score > 100) {
            throw new InvalidScoreException("Score must be between 0 and 100");
        }
    }
}

class InvalidScoreException extends Exception {
    InvalidScoreException(String message) {
        super(message);
    }
}
```

---

## 🪲 Bug Fix Exercises

1. **SafeDivisionBug.java** – Catches `Exception` broadly and swallows error message.
2. **FileReaderDemoBug.java** – Opens a file without closing and never handles `IOException`.

Refine catch blocks and adopt try-with-resources.

---

## 🧠 Practice Challenges

- 🧾 Build a log writer that appends errors to a text file.
- 🎯 Validate command-line arguments and throw custom exceptions on invalid input.
- 📂 Copy contents from one file to another using buffered streams.

---

## 🧘 Reflection Questions

- Which exceptions should bubble up vs. be handled locally?
- How does try-with-resources simplify cleanup?
- What insights did you gain from creating a custom exception?

---
