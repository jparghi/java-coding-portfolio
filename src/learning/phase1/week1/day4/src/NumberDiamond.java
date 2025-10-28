package learning.phase1.week1.day4.src;

/**
 * Prints a symmetric number diamond to reinforce nested loop control.
 */
public class NumberDiamond {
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
