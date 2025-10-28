# 🌟 Day 4 – Nested Loops & Patterns

Woohoo! You’ve conquered basic loops — now it’s time to layer them for mesmerizing console art. Nested loops sharpen logical thinking and prepare you for matrix-style problems that show up in interviews. Today is all about rhythm, alignment, and spotting tiny off-by-one bugs that can warp an entire pattern.

---

## 🎯 Learning Goals

By the end of Day 4 you will:

- ✅ Understand how outer vs. inner loops collaborate
- ✅ Control spacing, alignment, and symmetry in patterns
- ✅ Convert pattern descriptions into loop logic
- ✅ Practice debugging classic pattern mistakes

---

## 📘 Concept Review / Explanation

| Pattern Element | What It Controls | Typical Loop | Common Pitfall |
| --------------- | ---------------- | ------------ | --------------- |
| **Rows**        | Height / levels   | Outer loop   | Wrong bounds (`<` vs. `<=`) |
| **Columns**     | Characters per row | Inner loop | Forgetting resets for counters |
| **Spaces**      | Alignment / padding | Inner loop before symbols | Mixing tabs and spaces |
| **Symbols**     | Actual pattern     | Inner loop after spaces | Printing extra spaces |

🧠 **Mental Model:** For every row → print required spaces → print required symbols → move to next line. Trace the order on paper before coding.

---

## 💻 Working Example Programs

Each example is fully implemented under `src/` with the package `learning.phase1.week1.day4`.

### ✅ 1️⃣ StarPyramid.java – Left-Aligned Increasing Stars

```java
package learning.phase1.week1.day4.src;

public class StarPyramid {
    /**
     * Prints a simple left-aligned triangle of stars using nested loops.
     */
    public static void main(String[] args) {
        int height = 5;

        for (int row = 1; row <= height; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```

### ✅ 2️⃣ NumberDiamond.java – Symmetric Number Diamond

```java
package learning.phase1.week1.day4.src;

public class NumberDiamond {
    /**
     * Prints a centered diamond where numbers increase then decrease per row.
     */
    public static void main(String[] args) {
        int height = 4;

        for (int row = 1; row <= height; row++) {
            printRow(row, height);
        }
        for (int row = height - 1; row >= 1; row--) {
            printRow(row, height);
        }
    }

    private static void printRow(int row, int height) {
        for (int space = 0; space < height - row; space++) {
            System.out.print("  ");
        }
        for (int num = 1; num <= row; num++) {
            System.out.print(num + " ");
        }
        for (int num = row - 1; num >= 1; num--) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
```

### ✅ 3️⃣ HollowRectangle.java – Border-Only Rectangle

```java
package learning.phase1.week1.day4.src;

public class HollowRectangle {
    /**
     * Draws a hollow rectangle highlighting border control logic.
     */
    public static void main(String[] args) {
        int rows = 5;
        int cols = 9;

        for (int row = 1; row <= rows; row++) {
            for (int col = 1; col <= cols; col++) {
                if (row == 1 || row == rows || col == 1 || col == cols) {
                    System.out.print("#");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
```

---

## 🪲 Bug Fix Exercises

Each buggy file lives beside the working version. Try to read the output spec first, then debug.

1. **StarPyramidBug.java** – The inner loop never resets, causing fewer stars on later rows.
2. **NumberTriangleBug.java** – Spacing logic uses `<=` instead of `<`, breaking the triangle alignment.

Open the files, predict the output, and fix them until they mirror the working solutions.

---

## 🧠 Practice Challenges

- 🔺 Build a centered pyramid with `*` using user-input height.
- 🔢 Print Pascal’s Triangle up to `n` rows.
- ♟️ Draw a chessboard pattern (8x8) using `B` and `W` characters.

---

## 🧘 Reflection Questions

- Which nested loop caused you the most confusion? Why?
- How did you reason about spaces vs. symbols while planning a pattern?
- What debugging trick helped you track per-row values effectively?

---
