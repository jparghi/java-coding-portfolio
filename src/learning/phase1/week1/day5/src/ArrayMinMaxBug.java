package learning.phase1.week1.day5.src;

/**
 * Buggy min/max scan with incorrect comparison for the minimum value.
 */
public class ArrayMinMaxBug {
    public static void main(String[] args) {
        int[] scores = {72, 88, 95, 63, 91};
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int score : scores) {
            if (score > min) {
                min = score;
            }
            if (score > max) {
                max = score;
            }
        }

        System.out.println("Minimum score = " + min);
        System.out.println("Maximum score = " + max);
    }
}
