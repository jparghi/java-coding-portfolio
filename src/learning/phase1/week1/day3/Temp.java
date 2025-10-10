package learning.phase1.week1.day3;

import java.util.Scanner;

public class Temp {
  public static void main(String[] args) {

//    Scanner sc = new Scanner(System.in);
//    System.out.println("Enter a number to reverse");
//    int n = sc.nextInt();

    System.out.println(1%10);

    int n = 156;

    int rev=0;

    int sum = 0;

    while (n != 0) {
      int digit = n % 10;
      System.out.println("n%10 is " + digit);
      //sum += digit;
      rev = rev * 10 + digit;
      n /= 10;
    }
   // System.out.println("Sum of digits = " + sum);

    System.out.println("rev is " + rev);
    //System.out.println("Welcome");

    //print even numbers between 1-20 using while loop

    int i = 2;
//
//    while (i <= 20) {
//
//      if (i % 2 == 0) {
//        System.out.println(i + " is an Even Number. ");
//      }
//      i++;
//    }

//    //compute factorial of a number.
//
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Please enter the Number for which you want to count factorial = ");
//    int n = sc.nextInt();
//
//    int factorial = n;
//
//    while (n >= 2) {
//      factorial = factorial * (n-1);
//      n--;
//    }
//
//    System.out.println("factorial = " + factorial);
  }
}
