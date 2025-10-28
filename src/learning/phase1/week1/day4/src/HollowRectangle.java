package learning.phase1.week1.day4.src;

/**
 * Draws a hollow rectangle using nested loops and border checks.
 */
public class HollowRectangle {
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
