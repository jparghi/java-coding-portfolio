package learning.phase1.week1.week1_bugs;

public class LoopBug {
    public static void main(String[] args) {
        int i = 10;
        while (i > 0);
        {
            System.out.println(i);
            i--;
        }
    }
}