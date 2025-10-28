# 🧠 Day 8 – Functions & Methods Mastery

Welcome to Week 2! Methods are your building blocks for reusable logic. Today focuses on defining, calling, and organizing methods with clear parameters and return values.

---

## 🎯 Learning Goals

- ✅ Write methods with parameters and return types
- ✅ Differentiate between static vs. instance methods
- ✅ Pass arguments by value and understand scope
- ✅ Practice decomposing problems into reusable functions

---

## 📘 Concept Review / Explanation

| Concept | Why It Matters | Pitfall |
| ------- | -------------- | ------- |
| **Method Signature** | Defines name, parameters, and return type | Forgetting return type or mismatching parameters |
| **Scope** | Variables declared inside methods are local | Expecting local variables to persist outside |
| **Static Methods** | Utility logic tied to class | Attempting to access instance fields |
| **Return vs. Print** | `return` hands data back to caller | Printing but forgetting to return value |

🧩 **Checklist:** Break logic → name method → define parameters → return the result.

---

## 💻 Working Example Programs

All working files live under `src/` with package `learning.phase1.week2.day8`.

### ✅ 1️⃣ CalculatorMethods.java – Reusable Arithmetic Helpers

```java
package learning.phase1.week2.day8.src;

import java.util.Scanner;

public class CalculatorMethods {
    /**
     * Offers arithmetic methods and reuses them from main.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double b = scanner.nextDouble();

        System.out.println("Sum = " + add(a, b));
        System.out.println("Difference = " + subtract(a, b));
        System.out.println("Product = " + multiply(a, b));
        System.out.println("Quotient = " + divide(a, b));
    }

    public static double add(double x, double y) {
        return x + y;
    }

    public static double subtract(double x, double y) {
        return x - y;
    }

    public static double multiply(double x, double y) {
        return x * y;
    }

    public static double divide(double x, double y) {
        if (y == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return x / y;
    }
}
```

### ✅ 2️⃣ GreetingGenerator.java – Method Overloading

```java
package learning.phase1.week2.day8.src;

public class GreetingGenerator {
    /**
     * Demonstrates method overloading for versatile greetings.
     */
    public static void main(String[] args) {
        System.out.println(greet());
        System.out.println(greet("Sam"));
        System.out.println(greet("Dr.", "Taylor"));
    }

    public static String greet() {
        return "Hello there!";
    }

    public static String greet(String name) {
        return "Hello " + name + "!";
    }

    public static String greet(String title, String name) {
        return "Welcome " + title + " " + name + "!";
    }
}
```

### ✅ 3️⃣ PrimeChecker.java – Boolean Utility Method

```java
package learning.phase1.week2.day8.src;

import java.util.Scanner;

public class PrimeChecker {
    /**
     * Uses a helper method to decide if a number is prime.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        if (isPrime(number)) {
            System.out.println(number + " is prime.");
        } else {
            System.out.println(number + " is not prime.");
        }
    }

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
```

---

## 🪲 Bug Fix Exercises

1. **CalculatorMethodsBug.java** – The divide method returns `0` before validating denominator.
2. **PrimeCheckerBug.java** – Loop starts at `1`, making all numbers non-prime.

Refocus on method signatures and guard clauses.

---

## 🧠 Practice Challenges

- 🧮 Build a method `power(base, exponent)` without `Math.pow`.
- 🧱 Create a menu-driven program where each menu option maps to a method.
- 🔍 Write `countDigits(int number)` returning the number of digits.

---

## 🧘 Reflection Questions

- How did breaking logic into methods change your debugging approach?
- When should you throw exceptions vs. returning error codes?
- Which helper method felt most reusable today?

---
