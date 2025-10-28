# 🧩 Day 6 – Multi-Dimensional Arrays & Matrices

Level up! Today we extend loops into grids. 2D arrays unlock matrix math, board games, and spatial problems. Expect plenty of nested loops, index juggling, and row-column reasoning.

---

## 🎯 Learning Goals

- ✅ Declare and initialize 2D arrays
- ✅ Traverse matrices row-wise and column-wise
- ✅ Perform addition, transpose, and row/column aggregations
- ✅ Debug index mix-ups common in matrix algorithms

---

## 📘 Concept Review / Explanation

| Topic | Key Insight | Watch Out |
| ----- | ----------- | --------- |
| **Declaration** | `int[][] grid = new int[3][4];` | Forgetting second dimension |
| **Traversal** | Outer loop → rows, inner loop → columns | Swapping indices accidentally |
| **Transpose** | Swap `matrix[i][j]` with `matrix[j][i]` | Overwriting during in-place swap |
| **Row/Column Sum** | Reset accumulators each row/column | Leaving sums from previous iteration |

📐 **Visualization Hack:** Draw a 3x3 grid and label indices to guide nested loops.

---

## 💻 Working Example Programs

Find these implementations under `src/` in package `learning.phase1.week1.day6`.

### ✅ 1️⃣ MatrixAddition.java – Add Two Matrices

```java
package learning.phase1.week1.day6.src;

public class MatrixAddition {
    /**
     * Adds two matrices of equal dimension and prints the result.
     */
    public static void main(String[] args) {
        int[][] a = {
                {1, 3, 5},
                {2, 4, 6}
        };
        int[][] b = {
                {9, 8, 7},
                {6, 5, 4}
        };

        int rows = a.length;
        int cols = a[0].length;
        int[][] sum = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }

        printMatrix(sum);
    }

    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
```

### ✅ 2️⃣ MatrixTranspose.java – Flip Rows & Columns

```java
package learning.phase1.week1.day6.src;

public class MatrixTranspose {
    /**
     * Computes the transpose of a rectangular matrix.
     */
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] transpose = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }

        for (int[] row : transpose) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
```

### ✅ 3️⃣ RowColumnSum.java – Summaries per Row & Column

```java
package learning.phase1.week1.day6.src;

public class RowColumnSum {
    /**
     * Calculates the sum of each row and each column of a matrix.
     */
    public static void main(String[] args) {
        int[][] matrix = {
                {2, 1, 3},
                {0, 5, 7},
                {4, 6, 8}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        for (int i = 0; i < rows; i++) {
            int rowSum = 0;
            for (int j = 0; j < cols; j++) {
                rowSum += matrix[i][j];
            }
            System.out.println("Sum of row " + i + " = " + rowSum);
        }

        for (int j = 0; j < cols; j++) {
            int colSum = 0;
            for (int i = 0; i < rows; i++) {
                colSum += matrix[i][j];
            }
            System.out.println("Sum of column " + j + " = " + colSum);
        }
    }
}
```

---

## 🪲 Bug Fix Exercises

1. **MatrixAdditionBug.java** – Inner loop uses `<= cols` causing `ArrayIndexOutOfBoundsException`.
2. **MatrixTransposeBug.java** – Assigns `matrix[j][i]` to `transpose[i][j]`, effectively doing nothing.

Trace indices on paper before diving into fixes.

---

## 🧠 Practice Challenges

- 🔄 Implement matrix multiplication for compatible matrices.
- 🟥 Check if a square matrix is symmetric (`matrix[i][j] == matrix[j][i]`).
- 🧭 Find the largest element and its coordinates in a matrix.

---

## 🧘 Reflection Questions

- How do you decide which dimension controls the outer loop?
- What debugging strategy helps you visualize matrix traversal?
- Which matrix operation felt most intuitive today?

---
