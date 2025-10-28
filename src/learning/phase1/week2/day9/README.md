# 🏗️ Day 9 – Object-Oriented Programming I (Classes & Objects)

Time to think in objects! Today you’ll define blueprints, create instances, and manage state with constructors. This is foundational for all future OOP work.

---

## 🎯 Learning Goals

- ✅ Declare classes with fields and methods
- ✅ Use constructors to initialize objects cleanly
- ✅ Understand `this` keyword and encapsulation basics
- ✅ Practice modeling simple real-world entities

---

## 📘 Concept Review / Explanation

| Concept | Highlight | Pitfall |
| ------- | --------- | ------- |
| **Class vs. Object** | Class = blueprint, Object = instance | Forgetting to instantiate with `new` |
| **Constructor** | Sets initial state | Not initializing all fields |
| **Encapsulation** | Keep fields private, expose getters/setters | Directly exposing mutable fields |
| **`this` keyword** | Differentiates fields from parameters | Shadowing variables accidentally |

🏛️ **Mental Model:** Design nouns (classes) with verbs (methods) and data (fields).

---

## 💻 Working Example Programs

Working files are in `src/` under package `learning.phase1.week2.day9`.

### ✅ 1️⃣ StudentApp.java – Constructor & Getters

```java
package learning.phase1.week2.day9.src;

public class StudentApp {
    /**
     * Demonstrates object construction and getter usage.
     */
    public static void main(String[] args) {
        Student student = new Student("Alex Morgan", "S102", 8.7);
        System.out.println(student.getDisplayName());
        System.out.println("CGPA: " + student.getCgpa());
    }
}

class Student {
    private final String name;
    private final String id;
    private final double cgpa;

    Student(String name, String id, double cgpa) {
        this.name = name;
        this.id = id;
        this.cgpa = cgpa;
    }

    String getDisplayName() {
        return name + " (" + id + ")";
    }

    double getCgpa() {
        return cgpa;
    }
}
```

### ✅ 2️⃣ BankAccount.java – State & Behavior

```java
package learning.phase1.week2.day9.src;

public class BankAccount {
    /**
     * Models a simple bank account with deposit and withdraw behavior.
     */
    private final String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double openingBalance) {
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC1001", 500);
        account.deposit(250);
        account.withdraw(120);
        System.out.println("Final balance = " + account.getBalance());
    }
}
```

### ✅ 3️⃣ RectangleCalculator.java – Instance Methods for Computation

```java
package learning.phase1.week2.day9.src;

public class RectangleCalculator {
    /**
     * Calculates area and perimeter using instance methods.
     */
    private final double length;
    private final double width;

    public RectangleCalculator(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double area() {
        return length * width;
    }

    public double perimeter() {
        return 2 * (length + width);
    }

    public static void main(String[] args) {
        RectangleCalculator rectangle = new RectangleCalculator(5.5, 3.0);
        System.out.println("Area = " + rectangle.area());
        System.out.println("Perimeter = " + rectangle.perimeter());
    }
}
```

---

## 🪲 Bug Fix Exercises

1. **StudentAppBug.java** – Constructor forgets to assign the `id`, leading to `null` in display.
2. **BankAccountBug.java** – Deposit parameter shadows field due to missing `this`, balance never updates.

Trace initialization carefully and use `this` where needed.

---

## 🧠 Practice Challenges

- 🚌 Model a `BusTicket` class with fare calculation.
- 🎧 Create a `Song` class with play count tracking and increment method.
- 🧾 Implement a `Bill` class that aggregates line items and totals.

---

## 🧘 Reflection Questions

- How does encapsulation improve maintainability?
- Which constructor validations should you enforce in production code?
- How comfortable are you with separating state from behavior now?

---
