package learning.phase1.week1.week1_bugs;

public class SumBug {
    public static void main(String[] args) {
        int n = 123;
        int sum = 0;
        while (n > 0) {
            sum = sum + n % 10;
        }
        System.out.println(sum);
    }
}