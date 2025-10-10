Fantastic ⚡ — we’re now entering **Day 3: Loops & Iterations**, one of the most *critical* concepts for coding interviews and problem solving.

This is where your thinking starts turning into algorithmic reasoning.

---

# 🧩 **Day 3 – Loops, Iterations & Flow Control**

## 🎯 **Learning Goals**

By the end of today, you will:
✅ Master `for`, `while`, and `do-while` loops
✅ Understand the role of counters, accumulators, and termination conditions
✅ Spot and fix *infinite loop* errors
✅ Practice simple iterative problems to strengthen logic flow

---

## 🧱 **Concept Review (15–20 min)**

| Loop Type    | Syntax                         | When to Use                         |
| ------------ | ------------------------------ | ----------------------------------- |
| **for**      | `for(init; condition; update)` | When number of iterations is known  |
| **while**    | `while(condition)`             | When iterations depend on condition |
| **do-while** | `do { } while(condition);`     | When you need to run at least once  |

**Common loop mistakes:**

* Missing update (`i++`) → infinite loop
* Wrong boundary (`<=` vs `<`) → off-by-one error
* Using semicolon after loop header (`while(...);`) → dead loop

---

# 💻 **Day 3 Programs**

---

### ✅ **1️⃣ Print Numbers from 1 to 10**

```java
package learning.phase1.week1.day3;

public class PrintNumbers {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }
}
```

🧠 *Concept:* Counting loops and range control.

---

### ✅ **2️⃣ Print Even Numbers Between 1–20 Using while Loop**

```java
package learning.phase1.week1.day3;

public class EvenNumbers {
    public static void main(String[] args) {
        int i = 2;
        while (i <= 20) {
            System.out.print(i + " ");
            i += 2;
        }
    }
}
```

🧠 *Concept:* While loop progression and accumulator pattern.

---

### ✅ **3️⃣ Compute Factorial of a Number**

```java
package learning.phase1.week1.day3;
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        System.out.println("Factorial of " + n + " = " + fact);
    }
}
```

🧠 *Concept:* Iterative multiplication and initialization logic.

---

### ✅ **4️⃣ Sum of Digits of a Number**

```java
package learning.phase1.week1.day3;
import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum = 0;

        while (n != 0) {
            int digit = n % 10;
            sum += digit;
            n /= 10;
        }
        System.out.println("Sum of digits = " + sum);
    }
}
```

🧠 *Concept:* Decomposing number digit-by-digit.

---

### ✅ **5️⃣ Reverse a Number (Challenge)**

```java
package learning.phase1.week1.day3;
import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int rev = 0;

        while (n != 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n /= 10;
        }
        System.out.println("Reversed number = " + rev);
    }
}
```

🧠 *Concept:* Arithmetic manipulation and flow tracing.

---

# 🪲 **Buggy Code for Day 3**

---

### 🐞 **LoopBug.java**

```java
package learning.phase1.week1.day3;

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

🧩 **Bug Type:** Infinite loop due to stray semicolon.
🧠 **Hint:** That extra `;` breaks loop body association.

---

### 🐞 **PatternBug.java**

```java
package learning.phase1.week1.day3;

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

🧩 **Bug Type:** Logic error — wrong variable in inner loop update.
🧠 **Hint:** Check which counter increments inside each loop.

---

# 🧩 **Extra Challenges**

1. Print the multiplication table of any number (user input).
2. Print all odd numbers between 1–50.
3. Print sum of first `n` natural numbers using a `while` loop.

---

# 🧘 **Reflection Questions**

* What’s the difference between `while` and `do-while`?
* What happens if you forget to increment the loop variable?
* Can you rewrite a `for` loop as a `while`? Try it.

---
