package learning.phase1.week1.week1_bugs;

public class PatternBug {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}