package learning.phase1.week2.day8.src;

/**
 * Shows method overloading for greeting different inputs.
 */
public class GreetingGenerator {
    public static void main(String[] args) {
        System.out.println(greet());
        System.out.println(greet("Sam"));
        System.out.println(greet("Dr.", "Taylor"));
    }

    public static String greet() {
        return "Hello there!";
    }

    public static String greet(String name) {
        return "Hello " + name + "!";
    }

    public static String greet(String title, String name) {
        return "Welcome " + title + " " + name + "!";
    }
}
