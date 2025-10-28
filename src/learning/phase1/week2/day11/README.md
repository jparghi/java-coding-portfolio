# 🧱 Day 11 – Abstraction & Interfaces

Today we encapsulate intent! Abstract classes and interfaces let you define contracts that multiple implementations can follow.

---

## 🎯 Learning Goals

- ✅ Declare abstract classes with abstract methods
- ✅ Implement interfaces with concrete classes
- ✅ Use polymorphism via abstract references
- ✅ Understand when to choose abstract class vs. interface

---

## 📘 Concept Review / Explanation

| Concept | Highlights | Pitfall |
| ------- | ---------- | ------- |
| **Abstract Class** | Can include state + implemented methods + abstract methods | Forgetting to implement all abstract methods |
| **Interface** | Pure contract (methods, constants) | Using constructors (not allowed) |
| **Multiple Interfaces** | Class can implement many interfaces | Diamond conflicts if behavior unclear |
| **Template Method** | Abstract class defines steps, subclasses fill blanks | Skipping `super` call when required |

🧭 **Guideline:** Interface when you need capability promises; abstract class when sharing partial implementation.

---

## 💻 Working Example Programs

All working code is in `src/` with package `learning.phase1.week2.day11`.

### ✅ 1️⃣ PaymentProcessor.java – Interface Strategy

```java
package learning.phase1.week2.day11.src;

public class PaymentProcessor {
    /**
     * Demonstrates interface-based strategy switching.
     */
    public static void main(String[] args) {
        Payment credit = new CreditCardPayment();
        Payment upi = new UpiPayment();

        processPayment(credit, 1200);
        processPayment(upi, 799);
    }

    private static void processPayment(Payment payment, double amount) {
        System.out.println(payment.pay(amount));
    }
}

interface Payment {
    String pay(double amount);
}

class CreditCardPayment implements Payment {
    @Override
    public String pay(double amount) {
        return "Paid " + amount + " via Credit Card";
    }
}

class UpiPayment implements Payment {
    @Override
    public String pay(double amount) {
        return "Paid " + amount + " via UPI";
    }
}
```

### ✅ 2️⃣ ShapeAreaCalculator.java – Abstract Class Template

```java
package learning.phase1.week2.day11.src;

public class ShapeAreaCalculator {
    /**
     * Uses an abstract Shape to calculate area for various forms.
     */
    public static void main(String[] args) {
        Shape rectangle = new Rectangle(5, 3);
        Shape circle = new Circle(4);

        printArea(rectangle);
        printArea(circle);
    }

    private static void printArea(Shape shape) {
        System.out.println(shape.name() + " area = " + shape.area());
    }
}

abstract class Shape {
    abstract double area();

    String name() {
        return getClass().getSimpleName();
    }
}

class Rectangle extends Shape {
    private final double length;
    private final double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}
```

### ✅ 3️⃣ ReportGenerator.java – Multiple Interfaces

```java
package learning.phase1.week2.day11.src;

public class ReportGenerator {
    /**
     * Shows how a class can implement multiple interfaces.
     */
    public static void main(String[] args) {
        Exportable report = new PdfReport();
        report.export("Quarterly Results");
    }
}

interface Exportable {
    void export(String content);
}

interface Printable {
    void printPreview(String content);
}

class PdfReport implements Exportable, Printable {
    @Override
    public void export(String content) {
        printPreview(content);
        System.out.println("Exported PDF with content: " + content);
    }

    @Override
    public void printPreview(String content) {
        System.out.println("Previewing PDF: " + content);
    }
}
```

---

## 🪲 Bug Fix Exercises

1. **PaymentProcessorBug.java** – Class forgets to implement `pay`, leading to compilation errors.
2. **ShapeAreaCalculatorBug.java** – Abstract class constructor calls `area()` before subclass initialization, causing zero results.

Ensure contracts are fully implemented and watch constructor order.

---

## 🧠 Practice Challenges

- 🧾 Define an interface `Taxable` with `calculateTax()` and implement for `Salary` and `Invoice` classes.
- 🎮 Create an abstract `Game` class with `start()`, `play()`, `end()` template methods.
- 🌦️ Build a `WeatherService` interface with two concrete providers (API vs. Mock).

---

## 🧘 Reflection Questions

- When did an interface make your code more testable?
- Which abstraction today simplified client usage?
- How will you decide between abstract class and interface going forward?

---
