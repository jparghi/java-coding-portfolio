package learning.phase1.week1.day4.src;

/**
 * Buggy centered triangle; spacing loop runs one extra time causing misalignment.
 */
public class NumberTriangleBug {
    public static void main(String[] args) {
        int height = 4;

        for (int row = 1; row <= height; row++) {
            for (int space = 0; space <= height - row; space++) {
                System.out.print(" ");
            }
            for (int num = 1; num <= row; num++) {
                System.out.print(num);
            }
            for (int num = row - 1; num >= 1; num--) {
                System.out.print(num);
            }
            System.out.println();
        }
    }
}
