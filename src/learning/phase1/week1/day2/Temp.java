package learning.phase1.week1.day2;


import java.util.Scanner;

public class Temp {

  public static void main(String[] args) {
    //System.out.println("hello");

    //find the largest of 3 numbers.

//    int a = 2;
//    int b = 3;
//    int c = 5;
//
//    int largest = a;
//
//    if (largest < b) {
//      largest = b;
//    }
//
//    if (largest < c) {
//      largest = c;
//    }
//
//    System.out.println("largest number is: " + largest);
//
//    //find the largetst from n numbers.
//
//    // use switch to print weekdays.
//
//    Scanner sc = new Scanner(System.in);
//    System.out.println("enter a number: ");
//
//    int number = sc.nextInt();
//
//    switch (number)
//    {
//      case 1:
//        System.out.println("Monday");
//        break;
//      case 2:  System.out.println("Tuesday");
//      break;
//      case 3:  System.out.println("Wednesday");
//      break;
//      case 4:  System.out.println("Thursday");
//      break;
//      case 5:  System.out.println("Friday");
//      break;
//      case 6:  System.out.println("Saturday");
//      break;
//      case 7:  System.out.println("Sunday");
//      break;
//    }
//

    //making grade calculator

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your score");
    int score = sc.nextInt();


    if (score >= 90) {
      System.out.println("Grade A.");
    } else if (score >= 80) {
      System.out.println("Grade B.");
    } else if (score >= 70) {
      System.out.println("Grade C.");
    } else if (score >= 60) {
      System.out.println("Grade D.");
    } else {
      System.out.println("Grade F.");
    }

  }
}
