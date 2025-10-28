package learning.phase1.week1.day7.src;

/**
 * Demonstrates core String methods for inspection and transformation.
 */
public class StringMethodsDemo {
    public static void main(String[] args) {
        String phrase = "Hello Java";

        System.out.println("Length: " + phrase.length());
        System.out.println("First char: " + phrase.charAt(0));
        System.out.println("Substring(0, 5): " + phrase.substring(0, 5));
        System.out.println("Lowercase: " + phrase.toLowerCase());
        System.out.println("Uppercase: " + phrase.toUpperCase());
        System.out.println("Contains 'Java'? " + phrase.contains("Java"));
    }
}
