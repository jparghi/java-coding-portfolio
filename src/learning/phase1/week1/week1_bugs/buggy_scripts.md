Each snippet is intentionally broken in *one or more subtle ways* — syntax, logic, or runtime.
Your task each day:
1️⃣ Copy & paste it into IntelliJ / VS Code.
2️⃣ Try to compile → fix → run until it works.
3️⃣ Explain (in your own words) **what was wrong and why**.

---

## 🪲 **Day 1 – “Hello World Gone Wrong”**

```java
public class HelloBug {
    public static void main(String args) {
        System.out.println("Hello World")
    }
}
```

🧩 **Hint:** There are two syntax issues here (one with `main`, one with the print statement).

---

## 🪲 **Day 2 – “Switch Confusion”**

```java
public class WeekdayBug {
    public static void main(String[] args) {
        int day = 3;
        switch (day) {
            case 1: System.out.println("Monday");
            case 2: System.out.println("Tuesday");
            case 3: System.out.println("Wednesday");
            default: System.out.println("Invalid day");
        }
    }
}
```

🧩 **Hint:** Why does it print multiple lines instead of one?

---

## 🪲 **Day 3 – “Infinite Loop Mystery”**

```java
public class LoopBug {
    public static void main(String[] args) {
        int i = 10;
        while (i > 0);
        {
            System.out.println(i);
            i--;
        }
    }
}
```

🧩 **Hint:** Check carefully for stray punctuation — it changes flow.

---

## 🪲 **Day 4 – “Broken Pattern Printer”**

```java
public class PatternBug {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
```

🧩 **Hint:** It doesn’t stop — one loop variable is wrong.

---

## 🪲 **Day 5 – “Input Type Error”**

```java
import java.util.Scanner;

public class InputBug {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextLine();
        System.out.println("You are " + age + " years old.");
    }
}
```

🧩 **Hint:** The problem isn’t syntax — it’s *data type mismatch*.

---

## 🪲 **Day 6 – “Endless Sum”**

```java
public class SumBug {
    public static void main(String[] args) {
        int n = 123;
        int sum = 0;
        while (n > 0) {
            sum = sum + n % 10;
        }
        System.out.println(sum);
    }
}
```

🧩 **Hint:** What’s missing inside the loop that prevents progress?

---

## 🪲 **Day 7 – “Calculator Crash”**

```java
import java.util.Scanner;

public class CalcBug {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+': System.out.println("Result: " + (a + b)); break;
            case '-': System.out.println("Result: " + (a - b)); break;
            case '*': System.out.println("Result: " + (a * b)); break;
            case '/': System.out.println("Result: " + (a / b)); break;
            default: System.out.println("Invalid operator");
        }
    }
}
```

🧩 **Hint:** What happens if user enters `b = 0` and operator `/`?
Add logic to handle it gracefully.

---

## ✅ **Your Task Summary**

| Day | Bug Type | Focus Skill                                 |
| --- | -------- | ------------------------------------------- |
| 1   | Syntax   | Understanding method signature & semicolons |
| 2   | Logical  | Flow control in switch                      |
| 3   | Logical  | Loop flow control                           |
| 4   | Logical  | Nested loop variables                       |
| 5   | Runtime  | Scanner input types                         |
| 6   | Logical  | Loop termination condition                  |
| 7   | Runtime  | Defensive programming (divide-by-zero)      |

---
