package learning.phase1.week1.day4.src;

/**
 * Buggy version of the star pyramid. The inner loop counter is not reset correctly.
 */
public class StarPyramidBug {
    public static void main(String[] args) {
        int height = 5;
        int col = 1;

        for (int row = 1; row <= height; row++) {
            for (; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
