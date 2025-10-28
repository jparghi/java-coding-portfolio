package learning.phase1.week2.day9.src;

/**
 * Represents a rectangle with utility methods for area and perimeter.
 */
public class RectangleCalculator {
    private final double length;
    private final double width;

    public RectangleCalculator(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double area() {
        return length * width;
    }

    public double perimeter() {
        return 2 * (length + width);
    }

    public static void main(String[] args) {
        RectangleCalculator rectangle = new RectangleCalculator(5.5, 3.0);
        System.out.println("Area = " + rectangle.area());
        System.out.println("Perimeter = " + rectangle.perimeter());
    }
}
