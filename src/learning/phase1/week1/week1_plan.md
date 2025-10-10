Below is your **Week 1: Java Basics (Day 1–7 Schedule)**.
Each day has:

* 🎯 *Concept focus*
* 💻 *Coding exercises* (some guided, some for you to try)
* 🪲 *Debugging drill*
* 🧘 *Reflection prompt* (so your learning sticks long-term)

---

# 🗓️ **WEEK 1 – Java Basics: Variables, Loops & Conditionals**

---

### **🧩 Day 1 – Setup & Syntax Warm-up**

**🎯 Concept Focus:**

* Java program structure: `class`, `main`, `System.out.println`
* Data types: `int`, `double`, `char`, `boolean`, `String`
* Variables & naming conventions

**💻 Coding:**

1. Print your name, age, and city.
2. Compute area of a rectangle (input length, width → area).
3. Convert Celsius to Fahrenheit.

**🪲 Debugging Drill:**

```java
public class Hello {
    public static void main(String args) {
        System.out.println("Hello World")
    }
}
```

🧠 *Find the syntax errors and fix them.*

**🧘 Reflection:**

* What 3 common syntax mistakes did you make or notice?

---

### **🧩 Day 2 – Conditional Logic**

**🎯 Concept Focus:**

* `if`, `else if`, `else`, `switch`
* Comparison operators: `==`, `<`, `>`, `<=`, `>=`, `!=`

**💻 Coding:**

1. Check if a number is positive, negative, or zero.
2. Find the largest of 3 numbers.
3. Use `switch` to print weekday name (1–7 → Monday–Sunday).

**🪲 Debugging Drill:**

```java
int day = 3;
switch (day) {
    case 1: System.out.println("Mon");
    case 2: System.out.println("Tue");
    case 3: System.out.println("Wed");
    default: System.out.println("Invalid");
}
```

🧠 *Why does it print multiple lines? Fix it.*

**🧘 Reflection:**

* What’s the difference between `==` and `=` in Java?

---

### **🧩 Day 3 – Loops (for, while, do-while)**

**🎯 Concept Focus:**

* Loop syntax and flow
* Common mistakes (infinite loop, wrong condition)

**💻 Coding:**

1. Print numbers 1 to 10 using `for`.
2. Print even numbers 1–20 using `while`.
3. Compute factorial of a number using loop.

**🪲 Debugging Drill:**

```java
int i = 10;
while (i > 0);
{
    System.out.println(i);
    i--;
}
```

🧠 *Why is this an infinite loop? Fix it.*

**🧘 Reflection:**

* What are 3 ways to control loop flow?

---

### **🧩 Day 4 – Nested Loops & Patterns**

**🎯 Concept Focus:**

* Loop inside loop
* Understanding row/column logic

**💻 Coding:**

1. Print a right triangle of stars (`*`).
2. Print numbers pattern:

```
1
12
123
1234
12345
```

**🪲 Debugging Drill:**

```java
for (int i = 1; i <= 5; i++) {
    for (int j = 1; j <= i; i++) {
        System.out.print("*");
    }
    System.out.println();
}
```

🧠 *Spot the logical error.*

**🧘 Reflection:**

* Which pattern took you longest and why?

---

### **🧩 Day 5 – Input/Output & Basic Problem Solving**

**🎯 Concept Focus:**

* Using `Scanner` for input
* Handling integer vs float vs string input

**💻 Coding:**

1. Take user name & age → print greeting.
2. Input `n` → print sum of numbers from 1 to n.
3. Reverse a given number (1234 → 4321).

**🪲 Debugging Drill:**

```java
Scanner sc = new Scanner(System.in);
System.out.println("Enter your age: ");
int age = sc.nextLine();
```

🧠 *Why does this fail? How to fix input type mismatch?*

**🧘 Reflection:**

* What’s the difference between `next()`, `nextLine()`, and `nextInt()`?

---

### **🧩 Day 6 – Problem Solving & Edge Cases**

**🎯 Concept Focus:**

* Dry running (manual tracing)
* Edge case thinking (0, negative numbers, limits)

**💻 Coding:**

1. Check if a number is palindrome (121 → true).
2. Find sum of digits of a number.
3. Count number of digits in a number.

**🪲 Debugging Drill:**

```java
int n = 123;
int sum = 0;
while (n > 0) {
    sum = sum + n % 10;
}
System.out.println(sum);
```

🧠 *Why infinite loop? Fix it.*

**🧘 Reflection:**

* What kind of input values break your program?

---

### **🧩 Day 7 – Weekly Recap & Mini-Project**

**🎯 Concept Focus:**

* Integrate everything learned this week
* Practice typing without IntelliSense
* Learn to debug via compiler messages

**💻 Mini-Project: “Simple Calculator”**

* Input: 2 numbers and an operator (+, -, *, /)
* Output: Result
* Use `switch` for operations
* Handle invalid operator gracefully

**🪲 Debugging Drill:**
Deliberately introduce a divide-by-zero and handle it using `if`.

**🧘 Reflection:**

* What concept do you still hesitate with?
* On a scale of 1–10, how confident do you feel writing a Java program from scratch?

---

## 🔁 **Weekly Output**

✅ 15+ programs coded
✅ 7 debugging drills solved
✅ 7 reflections written
✅ 1 mini-project completed

