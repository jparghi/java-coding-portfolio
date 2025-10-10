package learning.phase1.week1.week1_bugs;

import java.util.Scanner;

public class InputBug {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextLine();
        System.out.println("You are " + age + " years old.");
    }
}