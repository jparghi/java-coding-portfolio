package learning.phase1.week1.day6.src;

/**
 * Calculates and prints the sum of each row and column in a matrix.
 */
public class RowColumnSum {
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
