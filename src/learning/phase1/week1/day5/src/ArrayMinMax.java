package learning.phase1.week1.day5.src;

/**
 * Finds the minimum and maximum values in a static integer array.
 */
public class ArrayMinMax {
    public static void main(String[] args) {
        int[] scores = {72, 88, 95, 63, 91};
        int min = scores[0];
        int max = scores[0];

        for (int score : scores) {
            if (score < min) {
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
