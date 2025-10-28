package learning.phase1.week1.day4.src;

/**
 * Demonstrates nested loops by printing a left-aligned triangle of stars.
 */
public class StarPyramid {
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
