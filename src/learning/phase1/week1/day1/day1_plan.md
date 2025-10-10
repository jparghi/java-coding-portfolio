Welcome to **Day 1 of your Holistic Java Mastery Plan (Week 1: Java Basics)**.
This is your warm-up day: we’ll build comfort with syntax, data types, variables, and printing output — the essential muscle memory.

---

## 🧩 **Day 1 – Setup & Syntax Warm-Up**

### 🎯 **Concept Focus**

* Java program structure (`class`, `main`, `System.out.println`)
* Variables and primitive data types (`int`, `double`, `char`, `boolean`)
* Basic arithmetic and formatted output

---

## 💻 **Programs to Code**

### ✅ **1️⃣ Print Your Name, Age, and City**

**Goal:** Learn how to declare variables and print in one line.

```java
package learning.phase1.week1.basics;

public class PrintDetails {
    public static void main(String[] args) {
        String name = "Jigish Parghi";
        int age = 38;
        String city = "Ottawa";

        System.out.println("Hi, my name is " + name +
                           ", I’m " + age + " years old and I live in " + city + ".");
    }
}
```

🧠 **Key Takeaway:**

* Strings use `"..."`, not `'...'`.
* Use `+` for concatenation.

---

### ✅ **2️⃣ Compute the Area of a Rectangle**

**Formula:** `Area = length × width`

```java
package learning.phase1.week1.basics;
import java.util.Scanner;

public class RectangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length: ");
        double length = sc.nextDouble();
        System.out.print("Enter width: ");
        double width = sc.nextDouble();

        double area = length * width;
        System.out.println("Area of rectangle = " + area);
    }
}
```

🧠 **Concepts:**

* Use `double` for decimal values.
* `Scanner` class reads input from user.

---

### ✅ **3️⃣ Convert Celsius to Fahrenheit**

**Formula:** `F = (C × 9/5) + 32`

```java
package learning.phase1.week1.basics;
import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;
        System.out.println("Temperature in Fahrenheit = " + fahrenheit);
    }
}
```

🧠 **Concepts:**

* Understand operator precedence in arithmetic.
* Multiplication/division must use numeric types, not strings.

---

## 🧪 **Extra Challenge (Optional)**

Create a program that takes **two numbers** and prints:

* Sum
* Difference
* Product
* Quotient

👉 Great for reinforcing arithmetic operators.

---

## 🪲 **Buggy Code Drill (from Day 1 Pack)**

```java
public class HelloBug {
    public static void main(String args) {
        System.out.println("Hello World")
    }
}
```

🔍 **Tasks:**

1. Try compiling it in IntelliJ.
2. Fix errors one by one (pay attention to `main` signature and punctuation).
3. Run the fixed version and note what caused each error.

---

## 🧘 **Reflection Prompt**

At the end of Day 1, write this in your notes:

* “What 3 syntax mistakes did I make or catch today?”
* “What’s the difference between compile-time and runtime errors?”

---

