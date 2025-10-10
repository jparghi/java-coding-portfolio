Welcome to **Day 2 of your Holistic Java Mastery (Week 1: Java Basics)**.
Today’s focus: **Conditionals and Decision-Making** — how your code *thinks* and *reacts* to different inputs.

---

# 🧩 **Day 2 – Conditional Logic (if, else, switch)**

## 🎯 **Learning Goals**

By the end of Day 2, you’ll:
✅ Master `if`, `else if`, `else`, and `switch`
✅ Understand boolean conditions and logical operators (`&&`, `||`, `!`)
✅ Handle user input that changes program flow
✅ Recognize and fix logic bugs (flow errors, missing `break`, etc.)

---

## 🧱 **Concept Review (15–20 min)**

| Concept       | Example                                                        | Key Insight                         |
| ------------- | -------------------------------------------------------------- | ----------------------------------- |
| `if` / `else` | `if(a > b) System.out.println(a); else System.out.println(b);` | Only one branch executes            |
| `else if`     | `if(a>0)... else if(a<0)... else...`                           | Check multiple cases                |
| `switch`      | `switch(day){ case 1: ... }`                                   | Use `break` to prevent fall-through |
| Logical ops   | `(a > b && b > c)`                                             | Combine conditions                  |

---

# 💻 **Day 2 Programs**

---

### ✅ **1️⃣ Check if a Number is Positive, Negative, or Zero**

```java
package learning.phase1.week1.day2;
import java.util.Scanner;

public class CheckSign {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n > 0)
            System.out.println("Positive");
        else if (n < 0)
            System.out.println("Negative");
        else
            System.out.println("Zero");
    }
}
```

**Concept:** nested `if` logic, mutually exclusive branches.

---

### ✅ **2️⃣ Find the Largest of Three Numbers**

```java
package learning.phase1.week1.day2;
import java.util.Scanner;

public class LargestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a >= b && a >= c)
            System.out.println(a + " is the largest.");
        else if (b >= a && b >= c)
            System.out.println(b + " is the largest.");
        else
            System.out.println(c + " is the largest.");
    }
}
```

**Concept:** use of logical `&&`.

---

### ✅ **3️⃣ Print Weekday Name using switch**

```java
package learning.phase1.week1.day2;
import java.util.Scanner;

public class WeekdayName {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day number (1–7): ");
        int day = sc.nextInt();

        switch (day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            case 4: System.out.println("Thursday"); break;
            case 5: System.out.println("Friday"); break;
            case 6: System.out.println("Saturday"); break;
            case 7: System.out.println("Sunday"); break;
            default: System.out.println("Invalid day number!");
        }
    }
}
```

**Concept:** switch-case flow control, importance of `break`.

---

### ✅ **4️⃣ Grade Calculator (Challenge)**

```java
package learning.phase1.week1.day2;
import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your score (0–100): ");
        int score = sc.nextInt();

        if (score >= 90)
            System.out.println("Grade: A");
        else if (score >= 80)
            System.out.println("Grade: B");
        else if (score >= 70)
            System.out.println("Grade: C");
        else if (score >= 60)
            System.out.println("Grade: D");
        else
            System.out.println("Grade: F");
    }
}
```

**Concept:** chained comparisons and range checking.

---

# 🪲 **Buggy Code for Day 2**

---

### 🐞 **day2_WeekdayBug.java**

```java
package learning.phase1.week1.day2;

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

🧩 **Bug Type:** Logical
🧠 **Hint:** Missing something between cases — causing multiple outputs.

---

### 🐞 **day2_LargestBug.java**

```java
package learning.phase1.week1.day2;
import java.util.Scanner;

public class LargestBug {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();

        if (a > b)
            if (a > c)
                System.out.println(a + " is largest");
        else if (b > c)
            System.out.println(b + " is largest");
        else
            System.out.println(c + " is largest");
    }
}
```

🧩 **Bug Type:** Logical indentation error.
🧠 **Hint:** Where do braces `{}` really belong?

---

# 🧠 **Challenge Yourself (Optional)**

Write a program that:

* Takes an integer from user
* Prints whether it’s divisible by **both 3 and 5**, **only 3**, **only 5**, or **none**.
  *(Classic FizzBuzz-style logic test.)*

---

# 🧘 **Reflection Questions**

1. What’s the difference between `==` and `=`?
2. What happens if you forget `break` in a switch case?
3. How can you handle invalid user input gracefully?

---
