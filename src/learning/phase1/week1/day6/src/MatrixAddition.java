package learning.phase1.week1.day6.src;

/**
 * Adds two same-sized matrices and prints the resulting matrix.
 */
public class MatrixAddition {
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
